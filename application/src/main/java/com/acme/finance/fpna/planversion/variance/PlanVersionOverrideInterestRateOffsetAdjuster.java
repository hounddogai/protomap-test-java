package com.acme.finance.fpna.planversion.variance;

public record PlanVersionOverrideInterestRateOffsetAdjuster(double weight) implements PlanVersionOverrideModifier {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(PlanVersionOverride item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
