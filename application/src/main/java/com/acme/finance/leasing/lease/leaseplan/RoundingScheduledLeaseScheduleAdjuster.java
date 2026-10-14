package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledLeaseScheduleAdjuster(double step) implements ScheduledLeaseScheduleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledLeaseSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
