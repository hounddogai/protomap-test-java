package com.acme.finance.revrec.standaloneprice.window;

public record MinimumGlobalStandalonePriceSlotAdjuster(double minimum) implements GlobalStandalonePriceSlotModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalStandalonePriceSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
