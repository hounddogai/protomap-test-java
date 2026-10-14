package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.Map;

public record UnitBankStatementExceptionAdjuster(Map<String, Double> factors) implements BankStatementExceptionFactor {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(BankStatementException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
