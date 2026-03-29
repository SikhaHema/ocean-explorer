package com.oceankata.explorer.service;

import com.oceankata.explorer.grid.Grid;
import com.oceankata.explorer.model.Command;
import com.oceankata.explorer.model.Position;

import java.util.ArrayList;
import java.util.List;

public class ProbeService {

    private final Grid grid;
    private Position current;
    private final List<Position> visited = new ArrayList<>();

    public ProbeService(Grid grid, Position start) {
        if (!grid.isValid(start)) {
            throw new IllegalArgumentException("Invalid starting position");
        }
        this.grid = grid;
        this.current = start;
        visited.add(start);
    }

    public void execute(Command command) {
        switch (command) {
            case LEFT -> current = current.withDirection(current.getDirection().left());
            case RIGHT -> current = current.withDirection(current.getDirection().right());
            case FORWARD -> move(1);
            case BACKWARD -> move(-1);
        }
    }

    public void execute(List<Command> commands) {
        for (Command c : commands) {
            execute(c);
        }
    }

    private void move(int step) {
        int dx = 0, dy = 0;

        switch (current.getDirection()) {
            case NORTH -> dy = step;
            case SOUTH -> dy = -step;
            case EAST -> dx = step;
            case WEST -> dx = -step;
        }

        Position next = current.move(dx, dy);

        if (grid.isValid(next)) {
            current = next;
            visited.add(next);
        }
    }

    public Position getCurrentPosition() {
        return current;
    }

    public List<Position> getVisited() {
        return visited;
    }
}
