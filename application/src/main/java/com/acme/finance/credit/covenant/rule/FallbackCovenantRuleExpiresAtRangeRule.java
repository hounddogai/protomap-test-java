package com.acme.finance.credit.covenant.rule;

import java.util.ArrayList;
import java.util.List;

public record FallbackCovenantRuleExpiresAtRangeRule(int min, int max) implements FallbackCovenantRuleRule {
    @Override
    public List<String> check(FallbackCovenantRule item) {
        int value = item.getExpiresAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("expires at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("expires at %s is above %s", value, max));
        }
        return problems;
    }
}
