package com.acme.finance.closeops.reconciliation.estimate;

import java.util.ArrayList;
import java.util.List;

public record BatchedReconciliationSnapshotRequiredNotesRule(
        String message) implements BatchedReconciliationSnapshotRule {
    @Override
    public List<String> check(BatchedReconciliationSnapshot item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
