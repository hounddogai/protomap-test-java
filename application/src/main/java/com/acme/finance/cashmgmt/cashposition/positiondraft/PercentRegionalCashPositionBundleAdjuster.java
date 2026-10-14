package com.acme.finance.cashmgmt.cashposition.positiondraft;

public record PercentRegionalCashPositionBundleAdjuster(double percent) implements RegionalCashPositionBundleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalCashPositionBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
