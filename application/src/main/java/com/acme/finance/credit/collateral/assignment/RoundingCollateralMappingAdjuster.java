package com.acme.finance.credit.collateral.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCollateralMappingAdjuster(double step) implements CollateralMappingModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CollateralMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
