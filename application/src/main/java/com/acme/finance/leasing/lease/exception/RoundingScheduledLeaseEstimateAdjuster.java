package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledLeaseEstimateAdjuster(double step) implements ScheduledLeaseEstimateModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledLeaseEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
