package com.acme.finance.taxops.filing.filingclaim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingFilingClaimAdjuster(double step) implements RollingFilingClaimModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingFilingClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
