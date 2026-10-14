package com.acme.finance.closeops.consolidation.rule;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationScoreEndsAtRangeRule(int min, int max) implements ConsolidationScoreRule {
    @Override
    public List<String> check(ConsolidationScore item) {
        int value = item.getEndsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ends at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
