package com.acme.finance.fpna.allocation.allocationoverride;

public record TieredAllocationOverrideTenorDaysOffsetAdjuster(
        double weight) implements TieredAllocationOverrideModifier {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(TieredAllocationOverride item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
