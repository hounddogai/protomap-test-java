package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.ArrayList;
import java.util.List;

public record FallbackReconciliationAdjustmentRequiredLabelRule(
        String message) implements FallbackReconciliationAdjustmentRule {
    @Override
    public List<String> check(FallbackReconciliationAdjustment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
