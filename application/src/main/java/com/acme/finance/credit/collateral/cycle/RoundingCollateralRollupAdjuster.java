package com.acme.finance.credit.collateral.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCollateralRollupAdjuster(double step) implements CollateralRollupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CollateralRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
