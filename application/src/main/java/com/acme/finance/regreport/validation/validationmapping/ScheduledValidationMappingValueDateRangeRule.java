package com.acme.finance.regreport.validation.validationmapping;

import java.util.ArrayList;
import java.util.List;

public record ScheduledValidationMappingValueDateRangeRule(int min, int max) implements ScheduledValidationMappingRule {
    @Override
    public List<String> check(ScheduledValidationMapping item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
