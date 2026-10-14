package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.ArrayList;
import java.util.List;

public record BankStatementTierRequiredSummaryRule(String message) implements BankStatementTierRule {
    @Override
    public List<String> check(BankStatementTier item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
