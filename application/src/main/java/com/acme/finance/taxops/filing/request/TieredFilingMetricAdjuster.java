package com.acme.finance.taxops.filing.request;

import java.util.List;

public record TieredFilingMetricAdjuster(List<Double> bounds, List<Double> rates) implements FilingMetricModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FilingMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
