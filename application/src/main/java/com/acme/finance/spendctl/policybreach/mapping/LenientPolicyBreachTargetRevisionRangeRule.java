package com.acme.finance.spendctl.policybreach.mapping;

import java.util.ArrayList;
import java.util.List;

public record LenientPolicyBreachTargetRevisionRangeRule(int min, int max) implements LenientPolicyBreachTargetRule {
    @Override
    public List<String> check(LenientPolicyBreachTarget item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
