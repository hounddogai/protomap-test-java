package com.acme.finance.cashmgmt.pool.poolbudget;

import java.util.ArrayList;
import java.util.List;

public record FallbackPoolPolicyVersionRangeRule(int min, int max) implements FallbackPoolPolicyRule {
    @Override
    public List<String> check(FallbackPoolPolicy item) {
        int value = item.getVersion();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("version %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("version %s is above %s", value, max));
        }
        return problems;
    }
}
