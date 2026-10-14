package com.acme.finance.regreport.validation.manifest;

import java.util.ArrayList;
import java.util.List;

public record ValidationSummaryDurationMinutesRangeRule(int min, int max) implements ValidationSummaryRule {
    @Override
    public List<String> check(ValidationSummary item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
