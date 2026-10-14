package com.acme.finance.revrec.standaloneprice.pricemanifest;

public record PercentLenientStandalonePriceManifestAdjuster(
        double percent) implements LenientStandalonePriceManifestModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientStandalonePriceManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
