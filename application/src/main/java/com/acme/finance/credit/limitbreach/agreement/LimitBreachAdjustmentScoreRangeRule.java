package com.acme.finance.credit.limitbreach.agreement;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachAdjustmentScoreRangeRule(double min, double max) implements LimitBreachAdjustmentRule {
    @Override
    public List<String> check(LimitBreachAdjustment item) {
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
