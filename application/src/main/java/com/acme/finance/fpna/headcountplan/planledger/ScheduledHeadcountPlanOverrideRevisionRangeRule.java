package com.acme.finance.fpna.headcountplan.planledger;

import java.util.ArrayList;
import java.util.List;

public record ScheduledHeadcountPlanOverrideRevisionRangeRule(
        int min,
        int max) implements ScheduledHeadcountPlanOverrideRule {
    @Override
    public List<String> check(ScheduledHeadcountPlanOverride item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
