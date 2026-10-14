package com.acme.finance.revrec.standaloneprice.bundle;

public record CapAdaptiveStandalonePriceBundleAdjuster(double cap) implements AdaptiveStandalonePriceBundleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveStandalonePriceBundle item, double value) {
        return Math.min(value, cap);
    }
}
