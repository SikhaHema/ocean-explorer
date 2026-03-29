package com.oceankata.explorer.test;

import com.oceankata.explorer.grid.Grid;
import com.oceankata.explorer.model.*;
import com.oceankata.explorer.service.ProbeService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ProbeServiceTest {

    @Test
    void shouldMoveForward() {
        Grid grid = new Grid(5,5);
        ProbeService service = new ProbeService(grid, new Position(2,2,Direction.NORTH));

        service.execute(Command.FORWARD);

        assertEquals(3, service.getCurrentPosition().getY());
    }

    @Test
    void shouldNotMoveOutsideGrid() {
        Grid grid = new Grid(3,3);
        ProbeService service = new ProbeService(grid, new Position(0,0,Direction.SOUTH));

        service.execute(Command.FORWARD);

        assertEquals(0, service.getCurrentPosition().getY());
    }

    @Test
    void shouldAvoidObstacle() {
        Grid grid = new Grid(5,5);
        grid.addObstacle(2,3);

        ProbeService service = new ProbeService(grid, new Position(2,2,Direction.NORTH));

        service.execute(Command.FORWARD);

        assertEquals(2, service.getCurrentPosition().getY());
    }

    @Test
    void shouldTurnCorrectly() {
        Grid grid = new Grid(5,5);
        ProbeService service = new ProbeService(grid, new Position(2,2,Direction.NORTH));

        service.execute(Command.LEFT);
        assertEquals(Direction.WEST, service.getCurrentPosition().getDirection());

        service.execute(Command.RIGHT);
        assertEquals(Direction.NORTH, service.getCurrentPosition().getDirection());
    }

    @Test
    void shouldTrackVisitedPositions() {
        Grid grid = new Grid(5,5);
        ProbeService service = new ProbeService(grid, new Position(2,2,Direction.NORTH));

        service.execute(Command.FORWARD);
        service.execute(Command.RIGHT);
        service.execute(Command.FORWARD);

        List<Position> visited = service.getVisited();

        assertTrue(visited.size() >= 3);
    }

    @Test
    void shouldExecuteMultipleCommands() {
        Grid grid = new Grid(5,5);
        ProbeService service = new ProbeService(grid, new Position(2,2,Direction.NORTH));

        service.execute(List.of(
                Command.FORWARD,
                Command.RIGHT,
                Command.FORWARD,
                Command.LEFT,
                Command.BACKWARD
        ));

        assertNotNull(service.getCurrentPosition());
    }

    @Test
    void shouldThrowExceptionForInvalidStart() {
        Grid grid = new Grid(2,2);

        assertThrows(IllegalArgumentException.class, () ->
                new ProbeService(grid, new Position(5,5,Direction.NORTH))
        );
    }

    @Test
    void shouldStaySameWhenBlockedByObstacle() {
        Grid grid = new Grid(5,5);
        grid.addObstacle(2,3);

        ProbeService service = new ProbeService(grid, new Position(2,2,Direction.NORTH));

        service.execute(Command.FORWARD);

        assertEquals(2, service.getCurrentPosition().getY());
    }
}
