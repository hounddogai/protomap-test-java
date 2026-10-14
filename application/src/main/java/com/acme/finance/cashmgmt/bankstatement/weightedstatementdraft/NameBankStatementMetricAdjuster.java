package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.Map;

public record NameBankStatementMetricAdjuster(Map<String, Double> factors) implements BankStatementMetricFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(BankStatementMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
