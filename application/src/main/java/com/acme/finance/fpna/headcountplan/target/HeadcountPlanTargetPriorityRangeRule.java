package com.acme.finance.fpna.headcountplan.target;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanTargetPriorityRangeRule(int min, int max) implements HeadcountPlanTargetRule {
    @Override
    public List<String> check(HeadcountPlanTarget item) {
        int value = item.getPriority();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("priority %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("priority %s is above %s", value, max));
        }
        return problems;
    }
}
