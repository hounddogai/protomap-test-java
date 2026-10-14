package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;

public record ScheduledSpendLimitMilestoneSegmentLengthRule(int maxLength) implements ScheduledSpendLimitMilestoneRule {
    @Override
    public List<String> check(ScheduledSpendLimitMilestone item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
