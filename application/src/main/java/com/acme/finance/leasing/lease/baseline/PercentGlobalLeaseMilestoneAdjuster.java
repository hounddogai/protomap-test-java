package com.acme.finance.leasing.lease.baseline;

public record PercentGlobalLeaseMilestoneAdjuster(double percent) implements GlobalLeaseMilestoneFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalLeaseMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
