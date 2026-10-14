package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingCollateralBatchAdjuster(double step) implements RollingCollateralBatchAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingCollateralBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
