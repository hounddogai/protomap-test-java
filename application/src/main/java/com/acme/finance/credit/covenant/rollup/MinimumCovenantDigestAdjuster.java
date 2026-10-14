package com.acme.finance.credit.covenant.rollup;

public record MinimumCovenantDigestAdjuster(double minimum) implements CovenantDigestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CovenantDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
