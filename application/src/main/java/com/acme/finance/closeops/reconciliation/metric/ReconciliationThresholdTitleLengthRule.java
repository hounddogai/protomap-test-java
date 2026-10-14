package com.acme.finance.closeops.reconciliation.metric;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationThresholdTitleLengthRule(int maxLength) implements ReconciliationThresholdRule {
    @Override
    public List<String> check(ReconciliationThreshold item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
