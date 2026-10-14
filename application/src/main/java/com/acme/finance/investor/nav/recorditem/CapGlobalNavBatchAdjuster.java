package com.acme.finance.investor.nav.recorditem;

public record CapGlobalNavBatchAdjuster(double cap) implements GlobalNavBatchAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalNavBatch item, double value) {
        return Math.min(value, cap);
    }
}
