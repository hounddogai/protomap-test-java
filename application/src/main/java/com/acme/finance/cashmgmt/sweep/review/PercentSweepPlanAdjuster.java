package com.acme.finance.cashmgmt.sweep.review;

public record PercentSweepPlanAdjuster(double percent) implements SweepPlanFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SweepPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
