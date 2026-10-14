package com.acme.finance.credit.collateral.batch;

public record FallbackCollateralPlanVersionOffsetAdjuster(double weight) implements FallbackCollateralPlanModifier {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(FallbackCollateralPlan item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
