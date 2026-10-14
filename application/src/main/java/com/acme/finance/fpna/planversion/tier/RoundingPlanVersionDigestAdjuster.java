package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPlanVersionDigestAdjuster(double step) implements PlanVersionDigestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PlanVersionDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
