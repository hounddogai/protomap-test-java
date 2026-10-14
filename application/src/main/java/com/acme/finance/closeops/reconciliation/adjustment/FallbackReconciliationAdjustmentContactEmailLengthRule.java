package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.ArrayList;
import java.util.List;

public record FallbackReconciliationAdjustmentContactEmailLengthRule(
        int maxLength) implements FallbackReconciliationAdjustmentRule {
    @Override
    public List<String> check(FallbackReconciliationAdjustment item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
