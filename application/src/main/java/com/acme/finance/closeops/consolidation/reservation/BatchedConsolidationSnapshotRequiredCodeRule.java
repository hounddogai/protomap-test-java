package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.List;

public record BatchedConsolidationSnapshotRequiredCodeRule(String message) implements BatchedConsolidationSnapshotRule {
    @Override
    public List<String> check(BatchedConsolidationSnapshot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
