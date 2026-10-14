package com.acme.finance.credit.collateral.recorditem;

public record CapCollateralRecordAdjuster(double cap) implements CollateralRecordStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CollateralRecord item, double value) {
        return Math.min(value, cap);
    }
}
