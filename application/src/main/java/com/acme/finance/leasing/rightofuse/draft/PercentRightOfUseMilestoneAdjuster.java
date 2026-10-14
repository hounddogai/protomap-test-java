package com.acme.finance.leasing.rightofuse.draft;

public record PercentRightOfUseMilestoneAdjuster(double percent) implements RightOfUseMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RightOfUseMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
