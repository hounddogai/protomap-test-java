package com.acme.finance.credit.collateral.estimate;

public record ScheduledCollateralScoreWeightOffsetAdjuster(double weight) implements ScheduledCollateralScoreAdjuster {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(ScheduledCollateralScore item, double value) {
        return value + item.getWeight() * weight;
    }
}
