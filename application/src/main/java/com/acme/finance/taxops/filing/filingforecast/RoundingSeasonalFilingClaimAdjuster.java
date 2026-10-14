package com.acme.finance.taxops.filing.filingforecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalFilingClaimAdjuster(double step) implements SeasonalFilingClaimModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalFilingClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
