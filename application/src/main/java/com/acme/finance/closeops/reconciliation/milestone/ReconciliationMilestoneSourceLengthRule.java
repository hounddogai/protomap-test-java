package com.acme.finance.closeops.reconciliation.milestone;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationMilestoneSourceLengthRule(int maxLength) implements ReconciliationMilestoneRule {
    @Override
    public List<String> check(ReconciliationMilestone item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
