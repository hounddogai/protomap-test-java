package com.acme.finance.fpna.headcountplan.planledger;

import java.util.ArrayList;
import java.util.List;

public record ScheduledHeadcountPlanOverrideStartsAtRangeRule(
        int min,
        int max) implements ScheduledHeadcountPlanOverrideRule {
    @Override
    public List<String> check(ScheduledHeadcountPlanOverride item) {
        int value = item.getStartsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("starts at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("starts at %s is above %s", value, max));
        }
        return problems;
    }
}
