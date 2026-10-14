package com.acme.finance.cashmgmt.sweep.batch;

public record SweepBatchBatchSizeOffsetAdjuster(double weight) implements SweepBatchStep {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(SweepBatch item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
