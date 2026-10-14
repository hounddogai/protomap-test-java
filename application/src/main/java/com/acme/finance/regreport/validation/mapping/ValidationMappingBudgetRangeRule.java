package com.acme.finance.regreport.validation.mapping;

import java.util.ArrayList;
import java.util.List;

public record ValidationMappingBudgetRangeRule(double min, double max) implements ValidationMappingRule {
    @Override
    public List<String> check(ValidationMapping item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
