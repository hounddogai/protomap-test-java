package com.acme.finance.leasing.lease.leaseplan;

import java.util.ArrayList;
import java.util.List;

public record ScheduledLeaseScheduleExposureRangeRule(double min, double max) implements ScheduledLeaseScheduleRule {
    @Override
    public List<String> check(ScheduledLeaseSchedule item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
