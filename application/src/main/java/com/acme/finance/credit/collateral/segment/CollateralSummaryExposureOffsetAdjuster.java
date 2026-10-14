package com.acme.finance.credit.collateral.segment;

public record CollateralSummaryExposureOffsetAdjuster(double weight) implements CollateralSummaryStep {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(CollateralSummary item, double value) {
        return value + item.getExposure() * weight;
    }
}
