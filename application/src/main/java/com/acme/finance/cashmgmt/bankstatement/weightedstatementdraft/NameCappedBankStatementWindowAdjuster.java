package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.Map;

public record NameCappedBankStatementWindowAdjuster(
        Map<String, Double> factors) implements CappedBankStatementWindowFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(CappedBankStatementWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
