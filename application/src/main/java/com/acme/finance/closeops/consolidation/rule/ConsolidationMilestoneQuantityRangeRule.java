package com.acme.finance.closeops.consolidation.rule;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationMilestoneQuantityRangeRule(int min, int max) implements ConsolidationMilestoneRule {
    @Override
    public List<String> check(ConsolidationMilestone item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
