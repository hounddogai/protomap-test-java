package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.Map;

public record UnitBatchedBankStatementMetricAdjuster(
        Map<String, Double> factors) implements BatchedBankStatementMetricAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(BatchedBankStatementMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
