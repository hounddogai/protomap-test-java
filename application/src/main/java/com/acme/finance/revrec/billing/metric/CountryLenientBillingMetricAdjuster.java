package com.acme.finance.revrec.billing.metric;

import java.util.Map;

public record CountryLenientBillingMetricAdjuster(Map<String, Double> factors) implements LenientBillingMetricModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(LenientBillingMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
