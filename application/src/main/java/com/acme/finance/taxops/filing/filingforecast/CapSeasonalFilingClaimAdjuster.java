package com.acme.finance.taxops.filing.filingforecast;

public record CapSeasonalFilingClaimAdjuster(double cap) implements SeasonalFilingClaimModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalFilingClaim item, double value) {
        return Math.min(value, cap);
    }
}
