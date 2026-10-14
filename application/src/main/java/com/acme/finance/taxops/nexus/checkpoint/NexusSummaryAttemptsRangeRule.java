package com.acme.finance.taxops.nexus.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record NexusSummaryAttemptsRangeRule(int min, int max) implements NexusSummaryRule {
    @Override
    public List<String> check(NexusSummary item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
