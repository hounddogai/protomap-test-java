package com.acme.finance.cashmgmt.pool.budget;

public record PercentPoolAssignmentAdjuster(double percent) implements PoolAssignmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PoolAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
