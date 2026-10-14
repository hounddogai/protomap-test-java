package com.acme.finance.credit.collateral.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCollateralSummaryAdjuster(double step) implements CollateralSummaryStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CollateralSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
