package com.acme.finance.cashmgmt.pool.poolbudget;

public record PercentLegacyPoolPlanAdjuster(double percent) implements LegacyPoolPlanAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyPoolPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
