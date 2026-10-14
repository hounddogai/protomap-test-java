package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingHeadcountPlanOverrideAdjuster(double step) implements HeadcountPlanOverrideFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(HeadcountPlanOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
