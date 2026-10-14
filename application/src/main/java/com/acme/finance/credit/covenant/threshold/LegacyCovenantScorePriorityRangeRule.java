package com.acme.finance.credit.covenant.threshold;

import java.util.ArrayList;
import java.util.List;

public record LegacyCovenantScorePriorityRangeRule(int min, int max) implements LegacyCovenantScoreRule {
    @Override
    public List<String> check(LegacyCovenantScore item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
