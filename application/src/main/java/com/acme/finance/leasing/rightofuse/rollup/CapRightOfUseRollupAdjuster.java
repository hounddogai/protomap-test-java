package com.acme.finance.leasing.rightofuse.rollup;

public record CapRightOfUseRollupAdjuster(double cap) implements RightOfUseRollupAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RightOfUseRollup item, double value) {
        return Math.min(value, cap);
    }
}
