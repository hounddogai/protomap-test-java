package com.acme.finance.closeops.reconciliation.plan;

import java.util.ArrayList;
import java.util.List;

public record ScheduledReconciliationRequestLabelLengthRule(
        int maxLength) implements ScheduledReconciliationRequestRule {
    @Override
    public List<String> check(ScheduledReconciliationRequest item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
