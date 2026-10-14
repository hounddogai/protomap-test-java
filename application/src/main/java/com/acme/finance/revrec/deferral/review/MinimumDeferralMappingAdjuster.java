package com.acme.finance.revrec.deferral.review;

public record MinimumDeferralMappingAdjuster(double minimum) implements DeferralMappingFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DeferralMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
