package com.acme.finance.taxops.nexus.bundle;

public record NexusCycleBatchSizeOffsetAdjuster(double weight) implements NexusCycleStep {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(NexusCycle item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
