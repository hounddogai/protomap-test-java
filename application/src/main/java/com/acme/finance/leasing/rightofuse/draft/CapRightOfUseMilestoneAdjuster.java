package com.acme.finance.leasing.rightofuse.draft;

public record CapRightOfUseMilestoneAdjuster(double cap) implements RightOfUseMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RightOfUseMilestone item, double value) {
        return Math.min(value, cap);
    }
}
