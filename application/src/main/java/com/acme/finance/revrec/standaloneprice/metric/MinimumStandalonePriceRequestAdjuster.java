package com.acme.finance.revrec.standaloneprice.metric;

public record MinimumStandalonePriceRequestAdjuster(double minimum) implements StandalonePriceRequestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StandalonePriceRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
