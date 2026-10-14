package com.acme.finance.credit.collateral.recorditem;

public record CapLenientCollateralTargetAdjuster(double cap) implements LenientCollateralTargetStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientCollateralTarget item, double value) {
        return Math.min(value, cap);
    }
}
