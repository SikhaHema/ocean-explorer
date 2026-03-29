package com.oceankata.explorer;

import com.oceankata.explorer.grid.Grid;
import com.oceankata.explorer.model.Command;
import com.oceankata.explorer.model.Direction;
import com.oceankata.explorer.model.Position;
import com.oceankata.explorer.service.ProbeService;

import java.util.List;

public class OceanExplorerApplication {

    public static void main(String[] args) {

        Grid grid = new Grid(5, 5);

        grid.addObstacle(2, 3);
        grid.addObstacle(1, 1);

        // Starting position
        Position start = new Position(2, 2, Direction.NORTH);

        // Create service
        ProbeService service = new ProbeService(grid, start);

        // Execute commands
        service.execute(List.of(
                Command.FORWARD,
                Command.FORWARD,
                Command.RIGHT,
                Command.FORWARD,
                Command.LEFT,
                Command.BACKWARD,
                Command.LEFT
        ));

        Position current = service.getCurrentPosition();
        System.out.println("Current Position:");
        System.out.println("X: " + current.getX());
        System.out.println("Y: " + current.getY());
        System.out.println("Direction: " + current.getDirection());

        System.out.println("\nVisited Positions:");
        service.getVisited().forEach(p ->
                System.out.println(p.getX() + "," + p.getY() + " -> " + p.getDirection())
        );
    }
}
