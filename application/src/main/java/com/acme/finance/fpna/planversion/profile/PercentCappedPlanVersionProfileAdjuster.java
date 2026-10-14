package com.acme.finance.fpna.planversion.profile;

public record PercentCappedPlanVersionProfileAdjuster(double percent) implements CappedPlanVersionProfileModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedPlanVersionProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
