package com.acme.finance.leasing.lease.leaserollup;

public record MinimumBatchedLeaseMilestoneAdjuster(double minimum) implements BatchedLeaseMilestoneStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedLeaseMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
