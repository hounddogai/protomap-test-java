package com.acme.finance.revrec.standaloneprice.ledger;

public record MinimumStandalonePriceOverrideAdjuster(double minimum) implements StandalonePriceOverrideFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StandalonePriceOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
