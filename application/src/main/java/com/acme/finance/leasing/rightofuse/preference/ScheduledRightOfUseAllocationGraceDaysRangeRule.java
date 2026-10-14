package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.List;

public record ScheduledRightOfUseAllocationGraceDaysRangeRule(
        int min,
        int max) implements ScheduledRightOfUseAllocationRule {
    @Override
    public List<String> check(ScheduledRightOfUseAllocation item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
