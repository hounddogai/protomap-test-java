package com.acme.finance.revrec.billing.metric;

import java.util.List;

public record TieredLenientBillingMetricAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientBillingMetricModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientBillingMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
