package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import java.util.Map;

public record LabelBankStatementBaselineAdjuster(Map<String, Double> factors) implements BankStatementBaselineModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(BankStatementBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
