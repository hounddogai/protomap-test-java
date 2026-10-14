package com.acme.finance.credit.collateral.cycle;

public record SeasonalCollateralCycleExposureOffsetAdjuster(double weight) implements SeasonalCollateralCycleStep {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(SeasonalCollateralCycle item, double value) {
        return value + item.getExposure() * weight;
    }
}
