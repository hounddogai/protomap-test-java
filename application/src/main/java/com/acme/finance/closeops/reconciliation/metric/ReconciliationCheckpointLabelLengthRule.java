package com.acme.finance.closeops.reconciliation.metric;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationCheckpointLabelLengthRule(int maxLength) implements ReconciliationCheckpointRule {
    @Override
    public List<String> check(ReconciliationCheckpoint item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
