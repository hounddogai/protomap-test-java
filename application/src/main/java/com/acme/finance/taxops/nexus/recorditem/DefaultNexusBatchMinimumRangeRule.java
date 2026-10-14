package com.acme.finance.taxops.nexus.recorditem;

import java.util.ArrayList;
import java.util.List;

public record DefaultNexusBatchMinimumRangeRule(double min, double max) implements DefaultNexusBatchRule {
    @Override
    public List<String> check(DefaultNexusBatch item) {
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
