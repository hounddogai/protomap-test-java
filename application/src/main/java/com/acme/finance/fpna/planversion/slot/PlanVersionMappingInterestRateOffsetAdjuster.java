package com.acme.finance.fpna.planversion.slot;

public record PlanVersionMappingInterestRateOffsetAdjuster(double weight) implements PlanVersionMappingModifier {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(PlanVersionMapping item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
