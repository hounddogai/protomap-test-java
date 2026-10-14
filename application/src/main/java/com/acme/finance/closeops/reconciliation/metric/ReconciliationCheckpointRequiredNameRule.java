package com.acme.finance.closeops.reconciliation.metric;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationCheckpointRequiredNameRule(String message) implements ReconciliationCheckpointRule {
    @Override
    public List<String> check(ReconciliationCheckpoint item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
