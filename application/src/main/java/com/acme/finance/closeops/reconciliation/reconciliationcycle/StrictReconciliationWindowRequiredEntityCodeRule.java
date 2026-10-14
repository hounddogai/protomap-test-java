package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.ArrayList;
import java.util.List;

public record StrictReconciliationWindowRequiredEntityCodeRule(
        String message) implements StrictReconciliationWindowRule {
    @Override
    public List<String> check(StrictReconciliationWindow item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
