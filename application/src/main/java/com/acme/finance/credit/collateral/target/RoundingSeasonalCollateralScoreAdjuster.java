package com.acme.finance.credit.collateral.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalCollateralScoreAdjuster(double step) implements SeasonalCollateralScoreFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalCollateralScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
