package com.acme.finance.investor.capitalcall.budget;

public record MinimumCapitalCallDigestAdjuster(double minimum) implements CapitalCallDigestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CapitalCallDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
