package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachProfileValueDateRangeRule(int min, int max) implements PolicyBreachProfileRule {
    @Override
    public List<String> check(PolicyBreachProfile item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
