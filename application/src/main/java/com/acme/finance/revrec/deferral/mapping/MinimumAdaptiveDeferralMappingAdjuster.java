package com.acme.finance.revrec.deferral.mapping;

public record MinimumAdaptiveDeferralMappingAdjuster(double minimum) implements AdaptiveDeferralMappingFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveDeferralMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
