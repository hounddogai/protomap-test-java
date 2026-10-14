package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientBillingMetricAdjuster(double step) implements LenientBillingMetricModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientBillingMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
