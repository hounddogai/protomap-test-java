package com.acme.finance.credit.collateral.batch;

public record PercentManualCollateralSegmentAdjuster(double percent) implements ManualCollateralSegmentModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualCollateralSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
