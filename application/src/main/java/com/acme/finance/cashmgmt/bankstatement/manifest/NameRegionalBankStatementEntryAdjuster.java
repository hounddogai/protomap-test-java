package com.acme.finance.cashmgmt.bankstatement.manifest;

import java.util.Map;

public record NameRegionalBankStatementEntryAdjuster(
        Map<String, Double> factors) implements RegionalBankStatementEntryModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(RegionalBankStatementEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
