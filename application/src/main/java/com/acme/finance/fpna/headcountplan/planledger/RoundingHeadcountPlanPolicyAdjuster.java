package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingHeadcountPlanPolicyAdjuster(double step) implements HeadcountPlanPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(HeadcountPlanPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
