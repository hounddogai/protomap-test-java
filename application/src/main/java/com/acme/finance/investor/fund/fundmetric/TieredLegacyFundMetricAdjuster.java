package com.acme.finance.investor.fund.fundmetric;

import java.util.List;

public record TieredLegacyFundMetricAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LegacyFundMetricFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LegacyFundMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
