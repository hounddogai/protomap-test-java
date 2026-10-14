package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.Map;

public record LabelPendingBankStatementRollupAdjuster(
        Map<String, Double> factors) implements PendingBankStatementRollupFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PendingBankStatementRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
