package com.acme.finance.closeops.elimination.segment;

import java.util.ArrayList;
import java.util.List;

public record CappedEliminationPlanEndsAtRangeRule(int min, int max) implements CappedEliminationPlanRule {
    @Override
    public List<String> check(CappedEliminationPlan item) {
        int value = item.getEndsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ends at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
