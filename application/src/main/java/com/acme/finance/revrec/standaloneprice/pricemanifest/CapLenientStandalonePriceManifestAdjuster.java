package com.acme.finance.revrec.standaloneprice.pricemanifest;

public record CapLenientStandalonePriceManifestAdjuster(double cap) implements LenientStandalonePriceManifestModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientStandalonePriceManifest item, double value) {
        return Math.min(value, cap);
    }
}
