package com.acme.finance.taxops.filing.filingclaim;

public record CapRollingFilingClaimAdjuster(double cap) implements RollingFilingClaimModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingFilingClaim item, double value) {
        return Math.min(value, cap);
    }
}
