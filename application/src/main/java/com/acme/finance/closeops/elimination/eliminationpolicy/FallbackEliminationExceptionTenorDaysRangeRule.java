package com.acme.finance.closeops.elimination.eliminationpolicy;

import java.util.ArrayList;
import java.util.List;

public record FallbackEliminationExceptionTenorDaysRangeRule(
        int min,
        int max) implements FallbackEliminationExceptionRule {
    @Override
    public List<String> check(FallbackEliminationException item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
