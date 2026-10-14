package com.acme.finance.fpna.driver.claim;

public record CapSeasonalDriverVarianceAdjuster(double cap) implements SeasonalDriverVarianceFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalDriverVariance item, double value) {
        return Math.min(value, cap);
    }
}
