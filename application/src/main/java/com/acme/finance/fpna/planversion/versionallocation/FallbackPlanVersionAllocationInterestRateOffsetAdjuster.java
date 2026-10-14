package com.acme.finance.fpna.planversion.versionallocation;

public record FallbackPlanVersionAllocationInterestRateOffsetAdjuster(
        double weight) implements FallbackPlanVersionAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(FallbackPlanVersionAllocation item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
