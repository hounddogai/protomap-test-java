package com.acme.finance.closeops.periodclose.mapping;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseMappingMarginRangeRule(double min, double max) implements PeriodCloseMappingRule {
    @Override
    public List<String> check(PeriodCloseMapping item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
