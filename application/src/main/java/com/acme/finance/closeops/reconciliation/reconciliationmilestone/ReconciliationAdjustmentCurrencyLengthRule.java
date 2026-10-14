package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationAdjustmentCurrencyLengthRule(int maxLength) implements ReconciliationAdjustmentRule {
    @Override
    public List<String> check(ReconciliationAdjustment item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
