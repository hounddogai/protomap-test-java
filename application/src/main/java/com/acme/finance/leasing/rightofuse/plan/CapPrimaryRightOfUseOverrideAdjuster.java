package com.acme.finance.leasing.rightofuse.plan;

public record CapPrimaryRightOfUseOverrideAdjuster(double cap) implements PrimaryRightOfUseOverrideStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryRightOfUseOverride item, double value) {
        return Math.min(value, cap);
    }
}
