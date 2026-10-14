package com.acme.finance.closeops.elimination.policy;

import java.util.ArrayList;
import java.util.List;

public record EliminationPolicyCreatedAtRangeRule(int min, int max) implements EliminationPolicyRule {
    @Override
    public List<String> check(EliminationPolicy item) {
        int value = item.getCreatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("created at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("created at %s is above %s", value, max));
        }
        return problems;
    }
}
