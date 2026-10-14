package com.acme.finance.closeops.accrual.digest;

public record MinimumLenientAccrualDigestAdjuster(double minimum) implements LenientAccrualDigestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientAccrualDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
