package com.acme.finance.revrec.standaloneprice.adjustment;

public record MinimumStandalonePriceAdjustmentAdjuster(double minimum) implements StandalonePriceAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StandalonePriceAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
