package com.acme.finance.cashmgmt.bankstatement.milestone;

import java.util.ArrayList;
import java.util.List;

public record BankStatementMilestoneRequiredNotesRule(String message) implements BankStatementMilestoneRule {
    @Override
    public List<String> check(BankStatementMilestone item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
