package com.acme.finance.revrec.standaloneprice.pricemanifest;

public record LenientStandalonePriceManifestThresholdOffsetAdjuster(
        double weight) implements LenientStandalonePriceManifestModifier {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(LenientStandalonePriceManifest item, double value) {
        return value + item.getThreshold() * weight;
    }
}
