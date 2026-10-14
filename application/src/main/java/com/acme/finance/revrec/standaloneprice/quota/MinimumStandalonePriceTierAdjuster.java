package com.acme.finance.revrec.standaloneprice.quota;

public record MinimumStandalonePriceTierAdjuster(double minimum) implements StandalonePriceTierFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StandalonePriceTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
