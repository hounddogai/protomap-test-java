package com.acme.finance.revrec.standaloneprice.pricetarget;

public record MinimumStandalonePriceWindowAdjuster(double minimum) implements StandalonePriceWindowModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StandalonePriceWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
