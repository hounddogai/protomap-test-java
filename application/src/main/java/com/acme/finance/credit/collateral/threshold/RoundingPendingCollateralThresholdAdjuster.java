package com.acme.finance.credit.collateral.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingCollateralThresholdAdjuster(double step) implements PendingCollateralThresholdModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingCollateralThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
