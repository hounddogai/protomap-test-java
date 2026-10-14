package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.Map;

public record CategoryBankStatementAgreementAdjuster(
        Map<String, Double> factors) implements BankStatementAgreementAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(BankStatementAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
