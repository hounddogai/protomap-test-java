package com.acme.finance.regreport.validation.manifest;

import java.util.ArrayList;
import java.util.List;

public record ValidationSummaryTenorDaysRangeRule(int min, int max) implements ValidationSummaryRule {
    @Override
    public List<String> check(ValidationSummary item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
