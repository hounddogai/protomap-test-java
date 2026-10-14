package com.acme.finance.credit.collateral.collateralthreshold;

public record PercentFallbackCollateralThresholdAdjuster(double percent) implements FallbackCollateralThresholdStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackCollateralThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
