package com.acme.finance.closeops.reconciliation.rollup;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationVarianceRequiredLabelRule(String message) implements ReconciliationVarianceRule {
    @Override
    public List<String> check(ReconciliationVariance item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
