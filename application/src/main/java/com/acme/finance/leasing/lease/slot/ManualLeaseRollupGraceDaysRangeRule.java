package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.List;

public record ManualLeaseRollupGraceDaysRangeRule(int min, int max) implements ManualLeaseRollupRule {
    @Override
    public List<String> check(ManualLeaseRollup item) {
        int value = item.getGraceDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("grace days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("grace days %s is above %s", value, max));
        }
        return problems;
    }
}
