package com.acme.finance.leasing.lease.baseline;

import java.util.ArrayList;
import java.util.List;

public record GlobalLeaseScheduleFxRateRangeRule(double min, double max) implements GlobalLeaseScheduleRule {
    @Override
    public List<String> check(GlobalLeaseSchedule item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
