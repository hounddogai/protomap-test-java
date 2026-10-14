package com.acme.finance.revrec.standaloneprice.pricemanifest;

public record MinimumLenientStandalonePriceManifestAdjuster(
        double minimum) implements LenientStandalonePriceManifestModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientStandalonePriceManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
