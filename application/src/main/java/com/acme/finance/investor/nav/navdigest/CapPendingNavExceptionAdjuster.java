package com.acme.finance.investor.nav.navdigest;

public record CapPendingNavExceptionAdjuster(double cap) implements PendingNavExceptionFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingNavException item, double value) {
        return Math.min(value, cap);
    }
}
