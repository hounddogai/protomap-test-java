package com.acme.finance.investor.nav.threshold;

public record NavCycleBatchSizeOffsetAdjuster(double weight) implements NavCycleAdjuster {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(NavCycle item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
