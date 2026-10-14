package com.acme.finance.fpna.headcountplan.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingHeadcountPlanClaimAdjuster(double step) implements HeadcountPlanClaimAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(HeadcountPlanClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
