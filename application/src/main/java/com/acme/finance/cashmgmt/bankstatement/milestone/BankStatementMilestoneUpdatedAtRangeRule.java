package com.acme.finance.cashmgmt.bankstatement.milestone;

import java.util.ArrayList;
import java.util.List;

public record BankStatementMilestoneUpdatedAtRangeRule(int min, int max) implements BankStatementMilestoneRule {
    @Override
    public List<String> check(BankStatementMilestone item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
