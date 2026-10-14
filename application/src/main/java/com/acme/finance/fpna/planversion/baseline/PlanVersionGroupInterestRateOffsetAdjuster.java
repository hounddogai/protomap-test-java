package com.acme.finance.fpna.planversion.baseline;

public record PlanVersionGroupInterestRateOffsetAdjuster(double weight) implements PlanVersionGroupFactor {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(PlanVersionGroup item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
