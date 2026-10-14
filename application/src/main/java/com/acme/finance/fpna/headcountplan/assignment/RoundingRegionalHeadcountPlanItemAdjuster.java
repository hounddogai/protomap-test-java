package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalHeadcountPlanItemAdjuster(double step) implements RegionalHeadcountPlanItemStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalHeadcountPlanItem item, double value) {
        return Numbers.roundTo(value, step);
    }
}
