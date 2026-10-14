package com.acme.finance.credit.collateral.batch;

public record ManualCollateralSegmentGraceDaysOffsetAdjuster(double weight) implements ManualCollateralSegmentModifier {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(ManualCollateralSegment item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
