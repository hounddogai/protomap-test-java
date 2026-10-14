package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnCheckpointCeilingRangeRule(
        double min,
        double max) implements StatutoryReturnCheckpointRule {
    @Override
    public List<String> check(StatutoryReturnCheckpoint item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
