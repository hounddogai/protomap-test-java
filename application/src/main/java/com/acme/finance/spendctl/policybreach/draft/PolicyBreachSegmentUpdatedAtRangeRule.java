package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachSegmentUpdatedAtRangeRule(int min, int max) implements PolicyBreachSegmentRule {
    @Override
    public List<String> check(PolicyBreachSegment item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
