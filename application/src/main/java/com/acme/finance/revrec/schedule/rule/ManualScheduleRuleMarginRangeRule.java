package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;

public record ManualScheduleRuleMarginRangeRule(double min, double max) implements ManualScheduleRuleRule {
    @Override
    public List<String> check(ManualScheduleRule item) {
        double value = item.getMargin();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("margin %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("margin %s is above %s", value, max));
        }
        return problems;
    }
}
