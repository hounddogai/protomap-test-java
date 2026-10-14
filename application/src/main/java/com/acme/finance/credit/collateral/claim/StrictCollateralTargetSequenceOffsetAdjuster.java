package com.acme.finance.credit.collateral.claim;

public record StrictCollateralTargetSequenceOffsetAdjuster(double weight) implements StrictCollateralTargetModifier {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(StrictCollateralTarget item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
