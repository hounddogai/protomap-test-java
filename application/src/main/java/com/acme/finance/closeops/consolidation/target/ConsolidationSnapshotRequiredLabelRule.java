package com.acme.finance.closeops.consolidation.target;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationSnapshotRequiredLabelRule(String message) implements ConsolidationSnapshotRule {
    @Override
    public List<String> check(ConsolidationSnapshot item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
