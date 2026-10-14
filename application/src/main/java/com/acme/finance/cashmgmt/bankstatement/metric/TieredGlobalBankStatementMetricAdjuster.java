package com.acme.finance.cashmgmt.bankstatement.metric;

import java.util.List;

public record TieredGlobalBankStatementMetricAdjuster(
        List<Double> bounds,
        List<Double> rates) implements GlobalBankStatementMetricFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(GlobalBankStatementMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
