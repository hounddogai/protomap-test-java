package com.acme.finance.revrec.standaloneprice.pricemanifest;

public record CapLenientStandalonePriceSlotAdjuster(double cap) implements LenientStandalonePriceSlotModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientStandalonePriceSlot item, double value) {
        return Math.min(value, cap);
    }
}
