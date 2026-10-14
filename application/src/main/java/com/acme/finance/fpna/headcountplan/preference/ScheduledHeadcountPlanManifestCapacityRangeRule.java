package com.acme.finance.fpna.headcountplan.preference;

import java.util.ArrayList;
import java.util.List;

public record ScheduledHeadcountPlanManifestCapacityRangeRule(
        int min,
        int max) implements ScheduledHeadcountPlanManifestRule {
    @Override
    public List<String> check(ScheduledHeadcountPlanManifest item) {
        int value = item.getCapacity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("capacity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("capacity %s is above %s", value, max));
        }
        return problems;
    }
}
