package com.acme.finance.credit.collateral.target;

public record MinimumSeasonalCollateralScoreAdjuster(double minimum) implements SeasonalCollateralScoreFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalCollateralScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
