package com.acme.finance.closeops.elimination.policy;

import java.util.ArrayList;
import java.util.List;

public record EliminationCheckpointWindowDaysRangeRule(int min, int max) implements EliminationCheckpointRule {
    @Override
    public List<String> check(EliminationCheckpoint item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
