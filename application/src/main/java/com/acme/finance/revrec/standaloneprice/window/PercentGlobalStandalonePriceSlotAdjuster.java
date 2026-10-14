package com.acme.finance.revrec.standaloneprice.window;

public record PercentGlobalStandalonePriceSlotAdjuster(double percent) implements GlobalStandalonePriceSlotModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalStandalonePriceSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
