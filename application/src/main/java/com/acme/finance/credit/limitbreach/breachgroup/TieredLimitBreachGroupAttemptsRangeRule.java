package com.acme.finance.credit.limitbreach.breachgroup;

import java.util.ArrayList;
import java.util.List;

public record TieredLimitBreachGroupAttemptsRangeRule(int min, int max) implements TieredLimitBreachGroupRule {
    @Override
    public List<String> check(TieredLimitBreachGroup item) {
        int value = item.getAttempts();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("attempts %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("attempts %s is above %s", value, max));
        }
        return problems;
    }
}
