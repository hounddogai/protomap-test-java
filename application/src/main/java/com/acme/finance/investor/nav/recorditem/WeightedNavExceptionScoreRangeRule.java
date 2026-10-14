package com.acme.finance.investor.nav.recorditem;

import java.util.ArrayList;
import java.util.List;

public record WeightedNavExceptionScoreRangeRule(double min, double max) implements WeightedNavExceptionRule {
    @Override
    public List<String> check(WeightedNavException item) {
        double value = item.getScore();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("score %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("score %s is above %s", value, max));
        }
        return problems;
    }
}
