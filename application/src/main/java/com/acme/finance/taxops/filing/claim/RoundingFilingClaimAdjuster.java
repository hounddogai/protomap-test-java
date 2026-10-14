package com.acme.finance.taxops.filing.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingClaimAdjuster(double step) implements FilingClaimAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
