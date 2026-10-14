package com.acme.finance.credit.creditline.profile;

public record MinimumFallbackCreditLineProfileAdjuster(double minimum) implements FallbackCreditLineProfileAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackCreditLineProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
