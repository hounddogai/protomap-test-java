package com.acme.finance.closeops.periodclose.agreement;

public record CapPendingPeriodCloseClaimAdjuster(double cap) implements PendingPeriodCloseClaimStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingPeriodCloseClaim item, double value) {
        return Math.min(value, cap);
    }
}
