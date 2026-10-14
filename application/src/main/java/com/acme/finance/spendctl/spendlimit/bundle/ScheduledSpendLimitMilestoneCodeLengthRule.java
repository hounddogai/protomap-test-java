package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;

public record ScheduledSpendLimitMilestoneCodeLengthRule(int maxLength) implements ScheduledSpendLimitMilestoneRule {
    @Override
    public List<String> check(ScheduledSpendLimitMilestone item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
