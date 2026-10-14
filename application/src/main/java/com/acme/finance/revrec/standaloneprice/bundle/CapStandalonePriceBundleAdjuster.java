package com.acme.finance.revrec.standaloneprice.bundle;

public record CapStandalonePriceBundleAdjuster(double cap) implements StandalonePriceBundleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StandalonePriceBundle item, double value) {
        return Math.min(value, cap);
    }
}
