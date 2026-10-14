package com.acme.finance.cashmgmt.pool.score;

public record ManualPoolScoreCapacityOffsetAdjuster(double weight) implements ManualPoolScoreStep {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(ManualPoolScore item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
