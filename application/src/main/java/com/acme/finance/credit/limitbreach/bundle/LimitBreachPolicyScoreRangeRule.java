package com.acme.finance.credit.limitbreach.bundle;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachPolicyScoreRangeRule(double min, double max) implements LimitBreachPolicyRule {
    @Override
    public List<String> check(LimitBreachPolicy item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
