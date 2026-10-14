package com.acme.finance.regreport.validation.milestone;

import java.util.ArrayList;
import java.util.List;

public record ValidationMilestoneValueDateRangeRule(int min, int max) implements ValidationMilestoneRule {
    @Override
    public List<String> check(ValidationMilestone item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
