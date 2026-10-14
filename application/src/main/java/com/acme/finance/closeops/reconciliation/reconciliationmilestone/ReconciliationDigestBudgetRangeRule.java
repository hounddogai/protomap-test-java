package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationDigestBudgetRangeRule(double min, double max) implements ReconciliationDigestRule {
    @Override
    public List<String> check(ReconciliationDigest item) {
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
