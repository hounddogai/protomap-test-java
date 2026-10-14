package com.acme.finance.taxops.filing.cycle;

import java.util.ArrayList;
import java.util.List;

public record GlobalFilingCycleCreatedAtRangeRule(int min, int max) implements GlobalFilingCycleRule {
    @Override
    public List<String> check(GlobalFilingCycle item) {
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
