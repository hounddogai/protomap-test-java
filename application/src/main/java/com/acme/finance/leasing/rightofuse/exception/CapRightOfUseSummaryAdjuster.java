package com.acme.finance.leasing.rightofuse.exception;

public record CapRightOfUseSummaryAdjuster(double cap) implements RightOfUseSummaryStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RightOfUseSummary item, double value) {
        return Math.min(value, cap);
    }
}
