package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public record JournalAssignmentBudgetRangeRule(double min, double max) implements JournalAssignmentRule {
    @Override
    public List<String> check(JournalAssignment item) {
        double value = item.getBudget();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("budget %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("budget %s is above %s", value, max));
        }
        return problems;
    }
}
