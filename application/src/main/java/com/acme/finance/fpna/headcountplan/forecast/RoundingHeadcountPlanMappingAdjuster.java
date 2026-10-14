package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingHeadcountPlanMappingAdjuster(double step) implements HeadcountPlanMappingStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(HeadcountPlanMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
