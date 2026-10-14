package com.acme.finance.closeops.consolidation.plan;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationPlanStartsAtRangeRule(int min, int max) implements ConsolidationPlanRule {
    @Override
    public List<String> check(ConsolidationPlan item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
