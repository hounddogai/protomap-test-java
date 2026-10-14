package com.acme.finance.credit.collateral.segment;

public record CapCollateralSummaryAdjuster(double cap) implements CollateralSummaryStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CollateralSummary item, double value) {
        return Math.min(value, cap);
    }
}
