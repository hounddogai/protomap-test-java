package com.acme.finance.closeops.periodclose.forecast;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPeriodCloseTemplateRequiredDescriptionRule(
        String message) implements SeasonalPeriodCloseTemplateRule {
    @Override
    public List<String> check(SeasonalPeriodCloseTemplate item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
