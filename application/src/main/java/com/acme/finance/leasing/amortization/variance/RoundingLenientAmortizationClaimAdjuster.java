package com.acme.finance.leasing.amortization.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientAmortizationClaimAdjuster(double step) implements LenientAmortizationClaimAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientAmortizationClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
