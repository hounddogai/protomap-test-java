package com.acme.finance.fpna.driver.plan;

public record PercentStrictDriverPlanAdjuster(double percent) implements StrictDriverPlanFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictDriverPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
