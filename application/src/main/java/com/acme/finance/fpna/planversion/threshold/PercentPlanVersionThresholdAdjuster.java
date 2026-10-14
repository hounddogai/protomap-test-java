package com.acme.finance.fpna.planversion.threshold;

public record PercentPlanVersionThresholdAdjuster(double percent) implements PlanVersionThresholdModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PlanVersionThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
