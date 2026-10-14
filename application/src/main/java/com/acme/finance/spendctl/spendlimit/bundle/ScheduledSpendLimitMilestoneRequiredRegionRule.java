package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;

public record ScheduledSpendLimitMilestoneRequiredRegionRule(
        String message) implements ScheduledSpendLimitMilestoneRule {
    @Override
    public List<String> check(ScheduledSpendLimitMilestone item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
