package com.acme.finance.credit.covenant.covenantrecord;

public record MinimumLegacyCovenantTargetAdjuster(double minimum) implements LegacyCovenantTargetStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyCovenantTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
