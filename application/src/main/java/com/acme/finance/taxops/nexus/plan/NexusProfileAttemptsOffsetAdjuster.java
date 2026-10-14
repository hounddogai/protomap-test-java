package com.acme.finance.taxops.nexus.plan;

public record NexusProfileAttemptsOffsetAdjuster(double weight) implements NexusProfileAdjuster {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(NexusProfile item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
