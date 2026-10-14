package com.acme.finance.investor.nav.checkpoint;

public record NavCheckpointCapacityOffsetAdjuster(double weight) implements NavCheckpointStep {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(NavCheckpoint item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
