package com.acme.finance.leasing.lease.recorditem;

import java.util.ArrayList;
import java.util.List;

public record PendingLeaseRecordCreatedAtRangeRule(int min, int max) implements PendingLeaseRecordRule {
    @Override
    public List<String> check(PendingLeaseRecord item) {
        int value = item.getCreatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("created at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("created at %s is above %s", value, max));
        }
        return problems;
    }
}
