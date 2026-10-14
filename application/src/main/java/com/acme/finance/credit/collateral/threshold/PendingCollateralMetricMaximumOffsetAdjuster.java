package com.acme.finance.credit.collateral.threshold;

public record PendingCollateralMetricMaximumOffsetAdjuster(double weight) implements PendingCollateralMetricStep {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(PendingCollateralMetric item, double value) {
        return value + item.getMaximum() * weight;
    }
}
