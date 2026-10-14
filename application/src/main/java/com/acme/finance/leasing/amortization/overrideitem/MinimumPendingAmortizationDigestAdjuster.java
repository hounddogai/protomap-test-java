package com.acme.finance.leasing.amortization.overrideitem;

public record MinimumPendingAmortizationDigestAdjuster(double minimum) implements PendingAmortizationDigestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingAmortizationDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
