package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictPlanVersionThresholdAdjuster(double step) implements StrictPlanVersionThresholdFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictPlanVersionThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
