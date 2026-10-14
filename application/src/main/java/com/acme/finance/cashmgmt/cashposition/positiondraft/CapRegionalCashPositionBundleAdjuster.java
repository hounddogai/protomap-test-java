package com.acme.finance.cashmgmt.cashposition.positiondraft;

public record CapRegionalCashPositionBundleAdjuster(double cap) implements RegionalCashPositionBundleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalCashPositionBundle item, double value) {
        return Math.min(value, cap);
    }
}
