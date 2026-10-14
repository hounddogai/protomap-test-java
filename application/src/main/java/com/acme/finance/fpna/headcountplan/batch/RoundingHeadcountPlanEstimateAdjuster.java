package com.acme.finance.fpna.headcountplan.batch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingHeadcountPlanEstimateAdjuster(double step) implements HeadcountPlanEstimateModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(HeadcountPlanEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
