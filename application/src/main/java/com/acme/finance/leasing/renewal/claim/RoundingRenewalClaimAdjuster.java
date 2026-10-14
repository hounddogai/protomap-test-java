package com.acme.finance.leasing.renewal.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRenewalClaimAdjuster(double step) implements RenewalClaimStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RenewalClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
