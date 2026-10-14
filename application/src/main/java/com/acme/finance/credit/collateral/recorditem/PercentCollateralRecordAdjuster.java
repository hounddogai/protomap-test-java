package com.acme.finance.credit.collateral.recorditem;

public record PercentCollateralRecordAdjuster(double percent) implements CollateralRecordStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CollateralRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
