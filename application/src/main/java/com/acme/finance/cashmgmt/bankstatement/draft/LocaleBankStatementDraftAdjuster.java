package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.Map;

public record LocaleBankStatementDraftAdjuster(Map<String, Double> factors) implements BankStatementDraftStep {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(BankStatementDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
