package com.acme.finance.cashmgmt.sweep.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record SweepRequestMinimumRangeRule(double min, double max) implements SweepRequestRule {
    @Override
    public List<String> check(SweepRequest item) {
        double value = item.getMinimum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("minimum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("minimum %s is above %s", value, max));
        }
        return problems;
    }
}
