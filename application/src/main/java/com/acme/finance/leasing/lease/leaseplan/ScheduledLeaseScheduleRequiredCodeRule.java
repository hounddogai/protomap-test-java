package com.acme.finance.leasing.lease.leaseplan;

import java.util.ArrayList;
import java.util.List;

public record ScheduledLeaseScheduleRequiredCodeRule(String message) implements ScheduledLeaseScheduleRule {
    @Override
    public List<String> check(ScheduledLeaseSchedule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
