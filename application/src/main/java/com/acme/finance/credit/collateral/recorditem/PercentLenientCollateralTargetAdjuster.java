package com.acme.finance.credit.collateral.recorditem;

public record PercentLenientCollateralTargetAdjuster(double percent) implements LenientCollateralTargetStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientCollateralTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
