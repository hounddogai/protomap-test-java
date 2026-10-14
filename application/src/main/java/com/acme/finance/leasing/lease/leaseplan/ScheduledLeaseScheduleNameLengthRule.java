package com.acme.finance.leasing.lease.leaseplan;

import java.util.ArrayList;
import java.util.List;

public record ScheduledLeaseScheduleNameLengthRule(int maxLength) implements ScheduledLeaseScheduleRule {
    @Override
    public List<String> check(ScheduledLeaseSchedule item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
