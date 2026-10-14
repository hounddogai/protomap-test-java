package com.acme.finance.closeops.reconciliation.budget;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationSummaryRequiredLedgerCodeRule(String message) implements ReconciliationSummaryRule {
    @Override
    public List<String> check(ReconciliationSummary item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
