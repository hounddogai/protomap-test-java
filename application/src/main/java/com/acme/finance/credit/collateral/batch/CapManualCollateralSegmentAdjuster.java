package com.acme.finance.credit.collateral.batch;

public record CapManualCollateralSegmentAdjuster(double cap) implements ManualCollateralSegmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualCollateralSegment item, double value) {
        return Math.min(value, cap);
    }
}
