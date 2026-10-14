package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingHeadcountPlanGroupAdjuster(double step) implements HeadcountPlanGroupStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(HeadcountPlanGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
