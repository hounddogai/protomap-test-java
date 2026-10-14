package com.acme.finance.revrec.standaloneprice.score;

public record MinimumStandalonePriceScoreAdjuster(double minimum) implements StandalonePriceScoreFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StandalonePriceScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
