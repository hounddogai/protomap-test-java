package com.acme.finance.fpna.allocation.plan;

public record CapAllocationSummaryAdjuster(double cap) implements AllocationSummaryFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationSummary item, double value) {
        return Math.min(value, cap);
    }
}
