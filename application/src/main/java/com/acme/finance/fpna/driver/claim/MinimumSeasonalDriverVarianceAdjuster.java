package com.acme.finance.fpna.driver.claim;

public record MinimumSeasonalDriverVarianceAdjuster(double minimum) implements SeasonalDriverVarianceFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalDriverVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
