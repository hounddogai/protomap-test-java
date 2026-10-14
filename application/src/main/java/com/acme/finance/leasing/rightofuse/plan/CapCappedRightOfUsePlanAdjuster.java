package com.acme.finance.leasing.rightofuse.plan;

public record CapCappedRightOfUsePlanAdjuster(double cap) implements CappedRightOfUsePlanFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedRightOfUsePlan item, double value) {
        return Math.min(value, cap);
    }
}
