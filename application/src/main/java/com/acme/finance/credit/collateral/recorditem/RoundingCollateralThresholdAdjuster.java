package com.acme.finance.credit.collateral.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCollateralThresholdAdjuster(double step) implements CollateralThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CollateralThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
