package com.acme.finance.cashmgmt.pool.milestone;

public record PercentPoolScoreAdjuster(double percent) implements PoolScoreStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PoolScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
