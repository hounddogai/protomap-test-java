package com.acme.finance.leasing.lease.milestone;

public record PercentStrictLeaseMilestoneAdjuster(double percent) implements StrictLeaseMilestoneModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictLeaseMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
