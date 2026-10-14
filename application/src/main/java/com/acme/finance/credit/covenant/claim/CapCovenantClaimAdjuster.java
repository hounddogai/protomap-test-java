package com.acme.finance.credit.covenant.claim;

public record CapCovenantClaimAdjuster(double cap) implements CovenantClaimStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CovenantClaim item, double value) {
        return Math.min(value, cap);
    }
}
