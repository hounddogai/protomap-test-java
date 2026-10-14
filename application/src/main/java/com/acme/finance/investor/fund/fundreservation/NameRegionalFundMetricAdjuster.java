package com.acme.finance.investor.fund.fundreservation;

import java.util.Map;

public record NameRegionalFundMetricAdjuster(Map<String, Double> factors) implements RegionalFundMetricFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(RegionalFundMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
