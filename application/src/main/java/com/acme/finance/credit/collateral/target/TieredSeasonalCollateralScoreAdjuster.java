package com.acme.finance.credit.collateral.target;

import java.util.List;

public record TieredSeasonalCollateralScoreAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalCollateralScoreFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalCollateralScore item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
