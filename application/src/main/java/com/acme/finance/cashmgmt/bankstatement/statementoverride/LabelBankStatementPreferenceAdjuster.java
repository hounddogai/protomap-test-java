package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.Map;

public record LabelBankStatementPreferenceAdjuster(Map<String, Double> factors) implements BankStatementPreferenceStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(BankStatementPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
