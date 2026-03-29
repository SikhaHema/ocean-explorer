package com.oceankata.explorer.grid;

import com.oceankata.explorer.model.Position;

import java.util.HashSet;
import java.util.Set;

public class Grid {

    private final int width;
    private final int height;
    private final Set<String> obstacles = new HashSet<>();

    public Grid(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void addObstacle(int x, int y) {
        obstacles.add(x + "," + y);
    }

    public boolean isValid(Position p) {
        if (p.getX() < 0 || p.getY() < 0) return false;
        if (p.getX() >= width || p.getY() >= height) return false;
        return !obstacles.contains(p.getX() + "," + p.getY());
    }
}
