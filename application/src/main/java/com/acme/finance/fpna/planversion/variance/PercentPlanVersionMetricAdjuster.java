package com.acme.finance.fpna.planversion.variance;

public record PercentPlanVersionMetricAdjuster(double percent) implements PlanVersionMetricAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PlanVersionMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
