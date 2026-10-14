package com.acme.finance.revrec.standaloneprice.bundle;

public record MinimumPendingStandalonePriceTierAdjuster(double minimum) implements PendingStandalonePriceTierModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingStandalonePriceTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
