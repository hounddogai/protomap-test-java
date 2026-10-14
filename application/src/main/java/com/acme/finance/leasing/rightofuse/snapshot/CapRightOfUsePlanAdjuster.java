package com.acme.finance.leasing.rightofuse.snapshot;

public record CapRightOfUsePlanAdjuster(double cap) implements RightOfUsePlanModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RightOfUsePlan item, double value) {
        return Math.min(value, cap);
    }
}
