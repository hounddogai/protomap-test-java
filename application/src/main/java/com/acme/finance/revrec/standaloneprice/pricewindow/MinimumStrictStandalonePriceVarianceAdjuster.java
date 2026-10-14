package com.acme.finance.revrec.standaloneprice.pricewindow;

public record MinimumStrictStandalonePriceVarianceAdjuster(
        double minimum) implements StrictStandalonePriceVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictStandalonePriceVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
