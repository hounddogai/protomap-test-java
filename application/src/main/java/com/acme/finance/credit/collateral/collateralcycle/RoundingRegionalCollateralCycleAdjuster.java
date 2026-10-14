package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalCollateralCycleAdjuster(double step) implements RegionalCollateralCycleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalCollateralCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
