package com.acme.finance.closeops.elimination.entry;

import java.util.ArrayList;
import java.util.List;

public record CappedEliminationCheckpointRequiredLabelRule(String message) implements CappedEliminationCheckpointRule {
    @Override
    public List<String> check(CappedEliminationCheckpoint item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
