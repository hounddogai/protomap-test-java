package com.acme.finance.leasing.rightofuse.digest;

public record PercentRollingRightOfUseMilestoneAdjuster(double percent) implements RollingRightOfUseMilestoneModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingRightOfUseMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
