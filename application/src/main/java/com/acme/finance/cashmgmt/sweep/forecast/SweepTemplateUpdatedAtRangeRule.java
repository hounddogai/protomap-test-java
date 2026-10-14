package com.acme.finance.cashmgmt.sweep.forecast;

import java.util.ArrayList;
import java.util.List;

public record SweepTemplateUpdatedAtRangeRule(int min, int max) implements SweepTemplateRule {
    @Override
    public List<String> check(SweepTemplate item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
