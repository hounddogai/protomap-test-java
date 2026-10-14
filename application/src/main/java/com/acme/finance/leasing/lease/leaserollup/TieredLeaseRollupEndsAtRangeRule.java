package com.acme.finance.leasing.lease.leaserollup;

import java.util.ArrayList;
import java.util.List;

public record TieredLeaseRollupEndsAtRangeRule(int min, int max) implements TieredLeaseRollupRule {
    @Override
    public List<String> check(TieredLeaseRollup item) {
        int value = item.getEndsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ends at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ends at %s is above %s", value, max));
        }
        return problems;
    }
}
