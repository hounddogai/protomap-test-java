package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallVarianceStartsAtRangeRule(int min, int max) implements CapitalCallVarianceRule {
    @Override
    public List<String> check(CapitalCallVariance item) {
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
