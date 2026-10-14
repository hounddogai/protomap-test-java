package com.acme.finance.fpna.planversion.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictPlanVersionRollupAdjuster(double step) implements StrictPlanVersionRollupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictPlanVersionRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
