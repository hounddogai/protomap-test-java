package com.acme.finance.credit.collateral.threshold;

public record PercentPendingCollateralThresholdAdjuster(double percent) implements PendingCollateralThresholdModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingCollateralThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
