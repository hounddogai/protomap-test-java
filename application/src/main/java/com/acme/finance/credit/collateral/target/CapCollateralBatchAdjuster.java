package com.acme.finance.credit.collateral.target;

public record CapCollateralBatchAdjuster(double cap) implements CollateralBatchFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CollateralBatch item, double value) {
        return Math.min(value, cap);
    }
}
