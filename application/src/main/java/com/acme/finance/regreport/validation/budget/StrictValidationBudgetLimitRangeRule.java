package com.acme.finance.regreport.validation.budget;

import java.util.ArrayList;
import java.util.List;

public record StrictValidationBudgetLimitRangeRule(int min, int max) implements StrictValidationBudgetRule {
    @Override
    public List<String> check(StrictValidationBudget item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
