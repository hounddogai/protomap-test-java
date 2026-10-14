package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationScoreRequiredLabelRule(String message) implements ReconciliationScoreRule {
    @Override
    public List<String> check(ReconciliationScore item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
