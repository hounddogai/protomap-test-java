package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.Map;

public record CountryBankStatementTargetAdjuster(Map<String, Double> factors) implements BankStatementTargetAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(BankStatementTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
