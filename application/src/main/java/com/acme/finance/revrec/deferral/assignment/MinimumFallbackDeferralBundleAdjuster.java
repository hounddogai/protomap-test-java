package com.acme.finance.revrec.deferral.assignment;

public record MinimumFallbackDeferralBundleAdjuster(double minimum) implements FallbackDeferralBundleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackDeferralBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
