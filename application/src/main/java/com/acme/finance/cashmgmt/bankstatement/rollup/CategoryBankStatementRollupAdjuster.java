package com.acme.finance.cashmgmt.bankstatement.rollup;

import java.util.Map;

public record CategoryBankStatementRollupAdjuster(Map<String, Double> factors) implements BankStatementRollupModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(BankStatementRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
