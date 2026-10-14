package com.acme.finance.credit.collateral.claim;

public record CapStrictCollateralTargetAdjuster(double cap) implements StrictCollateralTargetModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictCollateralTarget item, double value) {
        return Math.min(value, cap);
    }
}
