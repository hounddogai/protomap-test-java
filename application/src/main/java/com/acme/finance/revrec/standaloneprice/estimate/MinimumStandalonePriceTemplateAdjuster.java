package com.acme.finance.revrec.standaloneprice.estimate;

public record MinimumStandalonePriceTemplateAdjuster(double minimum) implements StandalonePriceTemplateModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StandalonePriceTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
