package com.acme.finance.closeops.periodclose.forecast;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPeriodCloseTemplateWindowDaysRangeRule(
        int min,
        int max) implements SeasonalPeriodCloseTemplateRule {
    @Override
    public List<String> check(SeasonalPeriodCloseTemplate item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
