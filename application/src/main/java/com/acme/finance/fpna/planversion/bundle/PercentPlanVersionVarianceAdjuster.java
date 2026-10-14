package com.acme.finance.fpna.planversion.bundle;

public record PercentPlanVersionVarianceAdjuster(double percent) implements PlanVersionVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PlanVersionVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
