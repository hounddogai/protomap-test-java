package com.acme.finance.investor.nav.proposal;

public record MinimumWeightedNavEntryAdjuster(double minimum) implements WeightedNavEntryModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedNavEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
