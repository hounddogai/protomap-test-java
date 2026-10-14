package com.acme.finance.taxops.filing.claim;

public record PercentFilingClaimAdjuster(double percent) implements FilingClaimAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FilingClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
