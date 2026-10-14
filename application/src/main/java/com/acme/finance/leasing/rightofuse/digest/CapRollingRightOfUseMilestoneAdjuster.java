package com.acme.finance.leasing.rightofuse.digest;

public record CapRollingRightOfUseMilestoneAdjuster(double cap) implements RollingRightOfUseMilestoneModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingRightOfUseMilestone item, double value) {
        return Math.min(value, cap);
    }
}
