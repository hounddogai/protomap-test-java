package com.acme.finance.fpna.headcountplan.planledger;

import java.util.ArrayList;
import java.util.List;

public record ScheduledHeadcountPlanOverrideRequiredNameRule(
        String message) implements ScheduledHeadcountPlanOverrideRule {
    @Override
    public List<String> check(ScheduledHeadcountPlanOverride item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
