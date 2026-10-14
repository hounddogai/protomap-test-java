package com.acme.finance.closeops.periodclose.rollup;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseTemplateCreatedAtRangeRule(int min, int max) implements PeriodCloseTemplateRule {
    @Override
    public List<String> check(PeriodCloseTemplate item) {
        int value = item.getCreatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("created at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("created at %s is above %s", value, max));
        }
        return problems;
    }
}
