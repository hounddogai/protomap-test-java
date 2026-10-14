package com.acme.finance.fpna.allocation.policy;

public record AllocationBaselineWindowDaysOffsetAdjuster(double weight) implements AllocationBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(AllocationBaseline item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
