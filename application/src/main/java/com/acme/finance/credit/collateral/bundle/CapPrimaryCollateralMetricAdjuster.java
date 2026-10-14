package com.acme.finance.credit.collateral.bundle;

public record CapPrimaryCollateralMetricAdjuster(double cap) implements PrimaryCollateralMetricStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryCollateralMetric item, double value) {
        return Math.min(value, cap);
    }
}
