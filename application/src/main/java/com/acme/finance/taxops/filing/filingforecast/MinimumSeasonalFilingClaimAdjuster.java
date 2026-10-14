package com.acme.finance.taxops.filing.filingforecast;

public record MinimumSeasonalFilingClaimAdjuster(double minimum) implements SeasonalFilingClaimModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalFilingClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
