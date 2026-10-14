package com.acme.finance.leasing.lease.leaserollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedLeaseMilestoneAdjuster(double step) implements BatchedLeaseMilestoneStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedLeaseMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
