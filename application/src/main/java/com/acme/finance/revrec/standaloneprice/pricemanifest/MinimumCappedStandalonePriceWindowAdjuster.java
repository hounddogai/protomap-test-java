package com.acme.finance.revrec.standaloneprice.pricemanifest;

public record MinimumCappedStandalonePriceWindowAdjuster(double minimum) implements CappedStandalonePriceWindowFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedStandalonePriceWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
