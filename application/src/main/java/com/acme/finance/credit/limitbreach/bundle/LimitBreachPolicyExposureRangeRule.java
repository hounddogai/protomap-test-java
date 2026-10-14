package com.acme.finance.credit.limitbreach.bundle;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachPolicyExposureRangeRule(double min, double max) implements LimitBreachPolicyRule {
    @Override
    public List<String> check(LimitBreachPolicy item) {
        double value = item.getExposure();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("exposure %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("exposure %s is above %s", value, max));
        }
        return problems;
    }
}
