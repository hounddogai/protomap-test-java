package com.acme.finance.credit.collateral.collateralcycle;

public record PercentRegionalCollateralCycleAdjuster(double percent) implements RegionalCollateralCycleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalCollateralCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
