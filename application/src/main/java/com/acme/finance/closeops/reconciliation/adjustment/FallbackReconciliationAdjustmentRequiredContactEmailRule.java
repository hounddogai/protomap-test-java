package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.ArrayList;
import java.util.List;

public record FallbackReconciliationAdjustmentRequiredContactEmailRule(
        String message) implements FallbackReconciliationAdjustmentRule {
    @Override
    public List<String> check(FallbackReconciliationAdjustment item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
