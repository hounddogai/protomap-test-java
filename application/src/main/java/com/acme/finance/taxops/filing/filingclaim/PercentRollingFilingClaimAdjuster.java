package com.acme.finance.taxops.filing.filingclaim;

public record PercentRollingFilingClaimAdjuster(double percent) implements RollingFilingClaimModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingFilingClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
