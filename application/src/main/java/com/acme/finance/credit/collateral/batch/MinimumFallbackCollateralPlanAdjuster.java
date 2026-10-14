package com.acme.finance.credit.collateral.batch;

public record MinimumFallbackCollateralPlanAdjuster(double minimum) implements FallbackCollateralPlanModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackCollateralPlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
