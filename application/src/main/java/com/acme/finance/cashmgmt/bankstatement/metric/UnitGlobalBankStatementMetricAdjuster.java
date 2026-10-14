package com.acme.finance.cashmgmt.bankstatement.metric;

import java.util.Map;

public record UnitGlobalBankStatementMetricAdjuster(
        Map<String, Double> factors) implements GlobalBankStatementMetricFactor {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(GlobalBankStatementMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
