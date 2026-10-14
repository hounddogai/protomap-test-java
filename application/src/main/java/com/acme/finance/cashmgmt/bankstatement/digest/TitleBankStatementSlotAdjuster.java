package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.Map;

public record TitleBankStatementSlotAdjuster(Map<String, Double> factors) implements BankStatementSlotFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(BankStatementSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
