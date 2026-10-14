package com.acme.finance.credit.collateral.collateralestimate;

public record PercentCollateralTierAdjuster(double percent) implements CollateralTierAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CollateralTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
