package com.acme.finance.credit.collateral.estimate;

public record CapTieredCollateralTargetAdjuster(double cap) implements TieredCollateralTargetFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredCollateralTarget item, double value) {
        return Math.min(value, cap);
    }
}
