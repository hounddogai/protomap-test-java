package com.acme.finance.taxops.filing.variance;

import java.util.ArrayList;
import java.util.List;

public record RollingFilingVarianceStartsAtRangeRule(int min, int max) implements RollingFilingVarianceRule {
    @Override
    public List<String> check(RollingFilingVariance item) {
        int value = item.getStartsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("starts at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("starts at %s is above %s", value, max));
        }
        return problems;
    }
}
