package com.acme.finance.investor.nav.proposal;

public record CapNavRecordAdjuster(double cap) implements NavRecordAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NavRecord item, double value) {
        return Math.min(value, cap);
    }
}
