package com.acme.finance.credit.collateral.batch;

public record CapFallbackCollateralPlanAdjuster(double cap) implements FallbackCollateralPlanModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackCollateralPlan item, double value) {
        return Math.min(value, cap);
    }
}
