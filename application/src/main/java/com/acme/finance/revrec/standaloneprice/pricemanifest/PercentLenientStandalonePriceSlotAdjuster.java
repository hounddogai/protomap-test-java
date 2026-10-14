package com.acme.finance.revrec.standaloneprice.pricemanifest;

public record PercentLenientStandalonePriceSlotAdjuster(double percent) implements LenientStandalonePriceSlotModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientStandalonePriceSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
