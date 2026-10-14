package com.acme.finance.closeops.periodclose.claim;

public record CapPeriodCloseClaimAdjuster(double cap) implements PeriodCloseClaimModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PeriodCloseClaim item, double value) {
        return Math.min(value, cap);
    }
}
