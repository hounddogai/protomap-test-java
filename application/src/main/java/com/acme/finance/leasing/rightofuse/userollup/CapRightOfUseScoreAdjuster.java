package com.acme.finance.leasing.rightofuse.userollup;

public record CapRightOfUseScoreAdjuster(double cap) implements RightOfUseScoreAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RightOfUseScore item, double value) {
        return Math.min(value, cap);
    }
}
