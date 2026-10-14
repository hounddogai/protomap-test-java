package com.acme.finance.fpna.planversion.preference;

public record PercentGlobalPlanVersionPreferenceAdjuster(double percent) implements GlobalPlanVersionPreferenceFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalPlanVersionPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
