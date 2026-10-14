package com.acme.finance.credit.collateral.target;

public record SeasonalCollateralScoreQuantityOffsetAdjuster(double weight) implements SeasonalCollateralScoreFactor {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(SeasonalCollateralScore item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
