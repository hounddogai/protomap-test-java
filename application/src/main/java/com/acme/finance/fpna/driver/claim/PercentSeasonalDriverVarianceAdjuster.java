package com.acme.finance.fpna.driver.claim;

public record PercentSeasonalDriverVarianceAdjuster(double percent) implements SeasonalDriverVarianceFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalDriverVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
