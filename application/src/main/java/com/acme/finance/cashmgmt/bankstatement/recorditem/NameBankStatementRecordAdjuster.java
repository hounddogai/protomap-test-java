package com.acme.finance.cashmgmt.bankstatement.recorditem;

import java.util.Map;

public record NameBankStatementRecordAdjuster(Map<String, Double> factors) implements BankStatementRecordModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(BankStatementRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
