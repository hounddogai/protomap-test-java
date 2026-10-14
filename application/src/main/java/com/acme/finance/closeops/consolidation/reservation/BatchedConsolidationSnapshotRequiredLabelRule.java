package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.List;

public record BatchedConsolidationSnapshotRequiredLabelRule(
        String message) implements BatchedConsolidationSnapshotRule {
    @Override
    public List<String> check(BatchedConsolidationSnapshot item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
