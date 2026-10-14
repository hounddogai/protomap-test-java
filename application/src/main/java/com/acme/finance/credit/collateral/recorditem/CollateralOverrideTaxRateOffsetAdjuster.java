package com.acme.finance.credit.collateral.recorditem;

public record CollateralOverrideTaxRateOffsetAdjuster(double weight) implements CollateralOverrideFactor {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(CollateralOverride item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
