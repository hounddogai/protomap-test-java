package com.acme.finance.credit.limitbreach.preference;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachClaimMarginRangeRule(double min, double max) implements LimitBreachClaimRule {
    @Override
    public List<String> check(LimitBreachClaim item) {
        double value = item.getMargin();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("margin %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("margin %s is above %s", value, max));
        }
        return problems;
    }
}
