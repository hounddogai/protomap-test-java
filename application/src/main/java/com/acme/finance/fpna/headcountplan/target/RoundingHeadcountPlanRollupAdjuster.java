package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingHeadcountPlanRollupAdjuster(double step) implements HeadcountPlanRollupModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(HeadcountPlanRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
