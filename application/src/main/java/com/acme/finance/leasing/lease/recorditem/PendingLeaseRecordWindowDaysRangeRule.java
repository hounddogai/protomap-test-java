package com.acme.finance.leasing.lease.recorditem;

import java.util.ArrayList;
import java.util.List;

public record PendingLeaseRecordWindowDaysRangeRule(int min, int max) implements PendingLeaseRecordRule {
    @Override
    public List<String> check(PendingLeaseRecord item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
