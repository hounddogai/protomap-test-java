package com.acme.finance.credit.collateral.collateralcycle;

public record CapRegionalCollateralCycleAdjuster(double cap) implements RegionalCollateralCycleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalCollateralCycle item, double value) {
        return Math.min(value, cap);
    }
}
