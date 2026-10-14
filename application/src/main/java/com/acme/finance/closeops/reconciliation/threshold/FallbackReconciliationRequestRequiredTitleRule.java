package com.acme.finance.closeops.reconciliation.threshold;

import java.util.ArrayList;
import java.util.List;

public record FallbackReconciliationRequestRequiredTitleRule(
        String message) implements FallbackReconciliationRequestRule {
    @Override
    public List<String> check(FallbackReconciliationRequest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
