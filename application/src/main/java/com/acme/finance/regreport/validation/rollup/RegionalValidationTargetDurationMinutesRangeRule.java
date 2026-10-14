package com.acme.finance.regreport.validation.rollup;

import java.util.ArrayList;
import java.util.List;

public record RegionalValidationTargetDurationMinutesRangeRule(
        int min,
        int max) implements RegionalValidationTargetRule {
    @Override
    public List<String> check(RegionalValidationTarget item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
