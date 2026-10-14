package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLeaseScheduleAdjuster(double step) implements LeaseScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LeaseSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
