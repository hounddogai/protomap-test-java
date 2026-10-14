package com.acme.finance.credit.collateral.baseline;

public record CapCollateralCycleAdjuster(double cap) implements CollateralCycleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CollateralCycle item, double value) {
        return Math.min(value, cap);
    }
}
