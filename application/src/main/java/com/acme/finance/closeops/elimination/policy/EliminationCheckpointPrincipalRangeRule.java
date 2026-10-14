package com.acme.finance.closeops.elimination.policy;

import java.util.ArrayList;
import java.util.List;

public record EliminationCheckpointPrincipalRangeRule(double min, double max) implements EliminationCheckpointRule {
    @Override
    public List<String> check(EliminationCheckpoint item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
