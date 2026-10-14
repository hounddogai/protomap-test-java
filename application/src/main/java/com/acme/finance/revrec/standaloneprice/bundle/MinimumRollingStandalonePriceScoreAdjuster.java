package com.acme.finance.revrec.standaloneprice.bundle;

public record MinimumRollingStandalonePriceScoreAdjuster(
        double minimum) implements RollingStandalonePriceScoreAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingStandalonePriceScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
