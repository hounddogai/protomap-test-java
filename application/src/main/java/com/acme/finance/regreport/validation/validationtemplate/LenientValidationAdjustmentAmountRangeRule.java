package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.List;

public record LenientValidationAdjustmentAmountRangeRule(
        double min,
        double max) implements LenientValidationAdjustmentRule {
    @Override
    public List<String> check(LenientValidationAdjustment item) {
        double value = item.getAmount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("amount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("amount %s is above %s", value, max));
        }
        return problems;
    }
}
