package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.ArrayList;
import java.util.List;

public record LegacyReconciliationVarianceRequiredLabelRule(
        String message) implements LegacyReconciliationVarianceRule {
    @Override
    public List<String> check(LegacyReconciliationVariance item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
