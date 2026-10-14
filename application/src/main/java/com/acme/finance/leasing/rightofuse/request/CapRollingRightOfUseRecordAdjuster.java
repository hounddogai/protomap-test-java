package com.acme.finance.leasing.rightofuse.request;

public record CapRollingRightOfUseRecordAdjuster(double cap) implements RollingRightOfUseRecordStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingRightOfUseRecord item, double value) {
        return Math.min(value, cap);
    }
}
