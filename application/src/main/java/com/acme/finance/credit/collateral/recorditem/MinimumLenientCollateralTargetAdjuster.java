package com.acme.finance.credit.collateral.recorditem;

public record MinimumLenientCollateralTargetAdjuster(double minimum) implements LenientCollateralTargetStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientCollateralTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
