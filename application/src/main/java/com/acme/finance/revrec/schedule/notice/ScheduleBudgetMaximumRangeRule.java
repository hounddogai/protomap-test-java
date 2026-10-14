package com.acme.finance.revrec.schedule.notice;

import java.util.ArrayList;
import java.util.List;

public record ScheduleBudgetMaximumRangeRule(double min, double max) implements ScheduleBudgetRule {
    @Override
    public List<String> check(ScheduleBudget item) {
        double value = item.getMaximum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("maximum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("maximum %s is above %s", value, max));
        }
        return problems;
    }
}
