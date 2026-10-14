package com.acme.finance.credit.collateral.collateralbundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalCollateralBundleAdjuster(double step) implements GlobalCollateralBundleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalCollateralBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
