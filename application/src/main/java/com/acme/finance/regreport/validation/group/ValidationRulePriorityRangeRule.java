package com.acme.finance.regreport.validation.group;

import java.util.ArrayList;
import java.util.List;

public record ValidationRulePriorityRangeRule(int min, int max) implements ValidationRuleRule {
    @Override
    public List<String> check(ValidationRule item) {
        int value = item.getPriority();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("priority %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("priority %s is above %s", value, max));
        }
        return problems;
    }
}
