package com.acme.finance.taxops.withholding.adjustment;

public record PercentLenientWithholdingPlanAdjuster(double percent) implements LenientWithholdingPlanFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientWithholdingPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
