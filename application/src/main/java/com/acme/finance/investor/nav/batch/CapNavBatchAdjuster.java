package com.acme.finance.investor.nav.batch;

public record CapNavBatchAdjuster(double cap) implements NavBatchFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NavBatch item, double value) {
        return Math.min(value, cap);
    }
}
