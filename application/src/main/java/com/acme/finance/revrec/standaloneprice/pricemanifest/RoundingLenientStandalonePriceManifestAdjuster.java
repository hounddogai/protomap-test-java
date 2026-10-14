package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientStandalonePriceManifestAdjuster(
        double step) implements LenientStandalonePriceManifestModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientStandalonePriceManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
