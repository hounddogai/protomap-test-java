package com.acme.finance.credit.collateral.cycle;

public record CollateralRollupInterestRateOffsetAdjuster(double weight) implements CollateralRollupAdjuster {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(CollateralRollup item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
