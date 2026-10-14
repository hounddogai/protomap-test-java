package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveEliminationCheckpointRequiredCodeRule(
        String message) implements AdaptiveEliminationCheckpointRule {
    @Override
    public List<String> check(AdaptiveEliminationCheckpoint item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
