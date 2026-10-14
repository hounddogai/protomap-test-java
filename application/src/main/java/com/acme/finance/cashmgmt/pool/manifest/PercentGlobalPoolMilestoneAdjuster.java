package com.acme.finance.cashmgmt.pool.manifest;

public record PercentGlobalPoolMilestoneAdjuster(double percent) implements GlobalPoolMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalPoolMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
