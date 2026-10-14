package com.acme.finance.taxops.nexus.budget;

import java.util.ArrayList;
import java.util.List;

public record NexusBudgetSequenceRangeRule(int min, int max) implements NexusBudgetRule {
    @Override
    public List<String> check(NexusBudget item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
