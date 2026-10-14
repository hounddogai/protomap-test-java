package com.acme.finance.credit.collateral.baseline;

public record PercentCollateralCycleAdjuster(double percent) implements CollateralCycleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CollateralCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
