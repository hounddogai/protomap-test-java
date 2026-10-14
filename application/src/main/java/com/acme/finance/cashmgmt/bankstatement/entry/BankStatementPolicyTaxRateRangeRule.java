package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.ArrayList;
import java.util.List;

public record BankStatementPolicyTaxRateRangeRule(double min, double max) implements BankStatementPolicyRule {
    @Override
    public List<String> check(BankStatementPolicy item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
