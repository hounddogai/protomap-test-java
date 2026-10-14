package com.acme.finance.credit.exposure.bundle;

import java.util.ArrayList;
import java.util.List;

public record CappedExposureBudgetUpdatedAtRangeRule(int min, int max) implements CappedExposureBudgetRule {
    @Override
    public List<String> check(CappedExposureBudget item) {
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
