package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.List;

public record EliminationPlanExpiresAtRangeRule(int min, int max) implements EliminationPlanRule {
    @Override
    public List<String> check(EliminationPlan item) {
        int value = item.getExpiresAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("expires at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
