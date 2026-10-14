package com.acme.finance.revrec.deferral.assignment;

public record MinimumDeferralDigestAdjuster(double minimum) implements DeferralDigestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DeferralDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
