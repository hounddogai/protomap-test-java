package com.acme.finance.revrec.standaloneprice.bundle;

public record MinimumStandalonePriceBundleAdjuster(double minimum) implements StandalonePriceBundleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StandalonePriceBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
