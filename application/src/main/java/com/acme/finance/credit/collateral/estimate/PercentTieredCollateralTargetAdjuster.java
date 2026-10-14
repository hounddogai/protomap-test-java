package com.acme.finance.credit.collateral.estimate;

public record PercentTieredCollateralTargetAdjuster(double percent) implements TieredCollateralTargetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredCollateralTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
