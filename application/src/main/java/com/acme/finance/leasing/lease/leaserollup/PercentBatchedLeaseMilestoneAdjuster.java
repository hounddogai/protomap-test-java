package com.acme.finance.leasing.lease.leaserollup;

public record PercentBatchedLeaseMilestoneAdjuster(double percent) implements BatchedLeaseMilestoneStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedLeaseMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
