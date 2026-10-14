package com.acme.finance.revrec.standaloneprice.bundle;

public record MinimumAdaptiveStandalonePriceBundleAdjuster(
        double minimum) implements AdaptiveStandalonePriceBundleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveStandalonePriceBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
