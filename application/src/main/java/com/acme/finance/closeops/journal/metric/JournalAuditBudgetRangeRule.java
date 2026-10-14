package com.acme.finance.closeops.journal.metric;

import java.util.ArrayList;
import java.util.List;

public record JournalAuditBudgetRangeRule(double min, double max) implements JournalAuditRule {
    @Override
    public List<String> check(JournalAudit item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
