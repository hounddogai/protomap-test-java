package com.acme.finance.credit.limitbreach.request;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachRuleThresholdRangeRule(double min, double max) implements LimitBreachRuleRule {
    @Override
    public List<String> check(LimitBreachRule item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
