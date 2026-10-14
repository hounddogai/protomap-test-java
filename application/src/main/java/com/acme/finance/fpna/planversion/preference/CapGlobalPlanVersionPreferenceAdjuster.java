package com.acme.finance.fpna.planversion.preference;

public record CapGlobalPlanVersionPreferenceAdjuster(double cap) implements GlobalPlanVersionPreferenceFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalPlanVersionPreference item, double value) {
        return Math.min(value, cap);
    }
}
