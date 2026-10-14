package com.acme.finance.fpna.planversion.rollup;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionAssignmentLimitRangeRule(int min, int max) implements PlanVersionAssignmentRule {
    @Override
    public List<String> check(PlanVersionAssignment item) {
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
