package com.acme.finance.credit.collateral.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingCollateralMetricAdjuster(double step) implements PendingCollateralMetricStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingCollateralMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
