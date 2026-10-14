package com.acme.finance.credit.covenant.allocation;

public record MinimumLenientCovenantVarianceAdjuster(double minimum) implements LenientCovenantVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientCovenantVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
