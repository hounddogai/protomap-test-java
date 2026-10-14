package com.acme.finance.credit.collateral.segment;

public record BatchedCollateralSegmentRevisionOffsetAdjuster(double weight) implements BatchedCollateralSegmentStep {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(BatchedCollateralSegment item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
