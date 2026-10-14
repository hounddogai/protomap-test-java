package com.acme.finance.credit.collateral.recorditem;

public record PercentCollateralOverrideAdjuster(double percent) implements CollateralOverrideFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CollateralOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
