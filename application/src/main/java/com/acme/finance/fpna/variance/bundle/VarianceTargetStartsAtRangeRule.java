package com.acme.finance.fpna.variance.bundle;

import java.util.ArrayList;
import java.util.List;

public record VarianceTargetStartsAtRangeRule(int min, int max) implements VarianceTargetRule {
    @Override
    public List<String> check(VarianceTarget item) {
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
