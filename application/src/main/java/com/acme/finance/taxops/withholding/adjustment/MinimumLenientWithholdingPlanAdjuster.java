package com.acme.finance.taxops.withholding.adjustment;

public record MinimumLenientWithholdingPlanAdjuster(double minimum) implements LenientWithholdingPlanFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientWithholdingPlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
