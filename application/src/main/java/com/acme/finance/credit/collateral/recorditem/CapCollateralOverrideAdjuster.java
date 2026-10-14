package com.acme.finance.credit.collateral.recorditem;

public record CapCollateralOverrideAdjuster(double cap) implements CollateralOverrideFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CollateralOverride item, double value) {
        return Math.min(value, cap);
    }
}
