package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalPlanVersionPreferenceAdjuster(double step) implements GlobalPlanVersionPreferenceFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalPlanVersionPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
