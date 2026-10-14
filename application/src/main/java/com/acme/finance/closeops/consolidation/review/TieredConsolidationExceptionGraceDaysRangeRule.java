package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public record TieredConsolidationExceptionGraceDaysRangeRule(
        int min,
        int max) implements TieredConsolidationExceptionRule {
    @Override
    public List<String> check(TieredConsolidationException item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
