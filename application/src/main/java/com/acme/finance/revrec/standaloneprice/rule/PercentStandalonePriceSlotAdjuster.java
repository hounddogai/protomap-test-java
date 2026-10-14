package com.acme.finance.revrec.standaloneprice.rule;

public record PercentStandalonePriceSlotAdjuster(double percent) implements StandalonePriceSlotAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StandalonePriceSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
