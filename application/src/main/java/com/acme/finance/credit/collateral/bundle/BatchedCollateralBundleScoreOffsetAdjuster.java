package com.acme.finance.credit.collateral.bundle;

public record BatchedCollateralBundleScoreOffsetAdjuster(double weight) implements BatchedCollateralBundleModifier {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(BatchedCollateralBundle item, double value) {
        return value + item.getScore() * weight;
    }
}
