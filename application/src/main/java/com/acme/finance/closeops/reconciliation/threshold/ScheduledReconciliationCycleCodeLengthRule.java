package com.acme.finance.closeops.reconciliation.threshold;

import java.util.ArrayList;
import java.util.List;

public record ScheduledReconciliationCycleCodeLengthRule(int maxLength) implements ScheduledReconciliationCycleRule {
    @Override
    public List<String> check(ScheduledReconciliationCycle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
