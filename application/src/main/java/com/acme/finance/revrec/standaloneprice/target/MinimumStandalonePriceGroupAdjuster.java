package com.acme.finance.revrec.standaloneprice.target;

public record MinimumStandalonePriceGroupAdjuster(double minimum) implements StandalonePriceGroupModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StandalonePriceGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
