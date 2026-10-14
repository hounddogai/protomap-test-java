package com.acme.finance.revrec.standaloneprice.pricemanifest;

public record LenientStandalonePriceSlotMaximumOffsetAdjuster(
        double weight) implements LenientStandalonePriceSlotModifier {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(LenientStandalonePriceSlot item, double value) {
        return value + item.getMaximum() * weight;
    }
}
