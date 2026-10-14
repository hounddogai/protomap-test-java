package com.acme.finance.closeops.elimination.claim;

import java.util.ArrayList;
import java.util.List;

public record DefaultEliminationVarianceUpdatedAtRangeRule(int min, int max) implements DefaultEliminationVarianceRule {
    @Override
    public List<String> check(DefaultEliminationVariance item) {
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
