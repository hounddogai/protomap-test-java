package com.acme.finance.closeops.reconciliation.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationLedgerRequiredNameRule(String message) implements ReconciliationLedgerRule {
    @Override
    public List<String> check(ReconciliationLedger item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
