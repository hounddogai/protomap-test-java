package com.acme.finance.credit.collateral.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalCollateralCycleAdjuster(double step) implements SeasonalCollateralCycleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalCollateralCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
