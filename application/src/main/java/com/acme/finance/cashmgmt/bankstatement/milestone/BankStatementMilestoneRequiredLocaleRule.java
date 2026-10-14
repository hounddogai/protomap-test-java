package com.acme.finance.cashmgmt.bankstatement.milestone;

import java.util.ArrayList;
import java.util.List;

public record BankStatementMilestoneRequiredLocaleRule(String message) implements BankStatementMilestoneRule {
    @Override
    public List<String> check(BankStatementMilestone item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
