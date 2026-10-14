package com.acme.finance.leasing.lease.notice;

public record PercentLeaseMilestoneAdjuster(double percent) implements LeaseMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LeaseMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
