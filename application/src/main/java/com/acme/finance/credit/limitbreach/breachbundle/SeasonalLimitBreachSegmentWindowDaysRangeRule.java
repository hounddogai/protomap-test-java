package com.acme.finance.credit.limitbreach.breachbundle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalLimitBreachSegmentWindowDaysRangeRule(
        int min,
        int max) implements SeasonalLimitBreachSegmentRule {
    @Override
    public List<String> check(SeasonalLimitBreachSegment item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
