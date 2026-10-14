package com.acme.finance.credit.covenant.threshold;

public record MinimumLegacyCovenantScoreAdjuster(double minimum) implements LegacyCovenantScoreAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyCovenantScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
