package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDeferralMetricAdjuster(double step) implements DeferralMetricStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DeferralMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
