package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.List;

public record LenientValidationAdjustmentRequiredTimezoneRule(
        String message) implements LenientValidationAdjustmentRule {
    @Override
    public List<String> check(LenientValidationAdjustment item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
