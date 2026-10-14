package com.acme.finance.credit.collateral.recorditem;

public record PercentCollateralThresholdAdjuster(double percent) implements CollateralThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CollateralThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
