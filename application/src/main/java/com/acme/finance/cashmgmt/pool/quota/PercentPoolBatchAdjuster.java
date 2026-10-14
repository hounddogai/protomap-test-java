package com.acme.finance.cashmgmt.pool.quota;

public record PercentPoolBatchAdjuster(double percent) implements PoolBatchAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PoolBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
