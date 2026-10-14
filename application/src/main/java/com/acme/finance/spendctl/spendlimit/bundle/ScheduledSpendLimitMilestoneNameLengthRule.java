package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;

public record ScheduledSpendLimitMilestoneNameLengthRule(int maxLength) implements ScheduledSpendLimitMilestoneRule {
    @Override
    public List<String> check(ScheduledSpendLimitMilestone item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
