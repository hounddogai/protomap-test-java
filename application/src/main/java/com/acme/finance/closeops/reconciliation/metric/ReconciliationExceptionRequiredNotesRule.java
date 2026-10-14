package com.acme.finance.closeops.reconciliation.metric;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationExceptionRequiredNotesRule(String message) implements ReconciliationExceptionRule {
    @Override
    public List<String> check(ReconciliationException item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
