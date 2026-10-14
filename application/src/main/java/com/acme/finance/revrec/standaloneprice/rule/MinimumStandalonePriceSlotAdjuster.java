package com.acme.finance.revrec.standaloneprice.rule;

public record MinimumStandalonePriceSlotAdjuster(double minimum) implements StandalonePriceSlotAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StandalonePriceSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
