package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationAdjustmentTitleLengthRule(int maxLength) implements ReconciliationAdjustmentRule {
    @Override
    public List<String> check(ReconciliationAdjustment item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
