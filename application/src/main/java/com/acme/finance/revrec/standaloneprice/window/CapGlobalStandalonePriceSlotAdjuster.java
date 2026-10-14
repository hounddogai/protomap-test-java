package com.acme.finance.revrec.standaloneprice.window;

public record CapGlobalStandalonePriceSlotAdjuster(double cap) implements GlobalStandalonePriceSlotModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalStandalonePriceSlot item, double value) {
        return Math.min(value, cap);
    }
}
