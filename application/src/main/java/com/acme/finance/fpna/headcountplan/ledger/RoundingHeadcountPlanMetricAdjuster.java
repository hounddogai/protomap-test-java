package com.acme.finance.fpna.headcountplan.ledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingHeadcountPlanMetricAdjuster(double step) implements HeadcountPlanMetricFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(HeadcountPlanMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
