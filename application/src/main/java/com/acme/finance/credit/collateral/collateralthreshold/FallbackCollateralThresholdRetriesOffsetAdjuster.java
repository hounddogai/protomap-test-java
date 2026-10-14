package com.acme.finance.credit.collateral.collateralthreshold;

public record FallbackCollateralThresholdRetriesOffsetAdjuster(
        double weight) implements FallbackCollateralThresholdStep {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(FallbackCollateralThreshold item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
