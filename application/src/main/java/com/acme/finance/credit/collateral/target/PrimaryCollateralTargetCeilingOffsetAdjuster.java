package com.acme.finance.credit.collateral.target;

public record PrimaryCollateralTargetCeilingOffsetAdjuster(double weight) implements PrimaryCollateralTargetAdjuster {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(PrimaryCollateralTarget item, double value) {
        return value + item.getCeiling() * weight;
    }
}
