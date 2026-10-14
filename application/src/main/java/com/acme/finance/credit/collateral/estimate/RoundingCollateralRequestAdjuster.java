package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCollateralRequestAdjuster(double step) implements CollateralRequestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CollateralRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
