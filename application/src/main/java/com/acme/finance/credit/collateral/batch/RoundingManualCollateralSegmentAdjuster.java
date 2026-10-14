package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualCollateralSegmentAdjuster(double step) implements ManualCollateralSegmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualCollateralSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
