package com.acme.finance.leasing.amortization.policy;

public record MinimumTieredAmortizationClaimAdjuster(double minimum) implements TieredAmortizationClaimModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredAmortizationClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
