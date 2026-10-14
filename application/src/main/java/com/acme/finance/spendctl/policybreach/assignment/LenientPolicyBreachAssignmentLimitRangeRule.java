package com.acme.finance.spendctl.policybreach.assignment;

import java.util.ArrayList;
import java.util.List;

public record LenientPolicyBreachAssignmentLimitRangeRule(
        int min,
        int max) implements LenientPolicyBreachAssignmentRule {
    @Override
    public List<String> check(LenientPolicyBreachAssignment item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
