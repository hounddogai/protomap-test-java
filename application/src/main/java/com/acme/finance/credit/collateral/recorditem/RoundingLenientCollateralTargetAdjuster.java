package com.acme.finance.credit.collateral.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientCollateralTargetAdjuster(double step) implements LenientCollateralTargetStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientCollateralTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
