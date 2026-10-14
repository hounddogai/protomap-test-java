package com.acme.finance.fpna.variance.cycle;

import java.util.ArrayList;
import java.util.List;

public record VarianceRollupAttemptsRangeRule(int min, int max) implements VarianceRollupRule {
    @Override
    public List<String> check(VarianceRollup item) {
        int value = item.getAttempts();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("attempts %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("attempts %s is above %s", value, max));
        }
        return problems;
    }
}
