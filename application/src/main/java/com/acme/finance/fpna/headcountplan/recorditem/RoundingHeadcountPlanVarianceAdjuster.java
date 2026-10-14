package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingHeadcountPlanVarianceAdjuster(double step) implements HeadcountPlanVarianceModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(HeadcountPlanVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
