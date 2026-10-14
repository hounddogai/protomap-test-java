package com.acme.finance.credit.collateral.collateralcycle;

public record RegionalCollateralCycleWeightOffsetAdjuster(double weight) implements RegionalCollateralCycleFactor {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(RegionalCollateralCycle item, double value) {
        return value + item.getWeight() * weight;
    }
}
