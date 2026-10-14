package com.acme.finance.leasing.lease.leaseplan;

import java.util.ArrayList;
import java.util.List;

public record ScheduledLeaseScheduleCategoryLengthRule(int maxLength) implements ScheduledLeaseScheduleRule {
    @Override
    public List<String> check(ScheduledLeaseSchedule item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
