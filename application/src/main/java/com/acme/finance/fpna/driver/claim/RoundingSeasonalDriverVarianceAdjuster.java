package com.acme.finance.fpna.driver.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalDriverVarianceAdjuster(double step) implements SeasonalDriverVarianceFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalDriverVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
