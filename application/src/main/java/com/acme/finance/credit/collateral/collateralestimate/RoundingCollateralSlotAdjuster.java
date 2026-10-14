package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCollateralSlotAdjuster(double step) implements CollateralSlotAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CollateralSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
