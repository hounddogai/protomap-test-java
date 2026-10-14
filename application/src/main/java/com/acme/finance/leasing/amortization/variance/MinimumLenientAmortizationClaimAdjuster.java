package com.acme.finance.leasing.amortization.variance;

public record MinimumLenientAmortizationClaimAdjuster(double minimum) implements LenientAmortizationClaimAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientAmortizationClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
