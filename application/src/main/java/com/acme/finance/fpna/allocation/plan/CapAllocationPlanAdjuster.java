package com.acme.finance.fpna.allocation.plan;

public record CapAllocationPlanAdjuster(double cap) implements AllocationPlanModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationPlan item, double value) {
        return Math.min(value, cap);
    }
}
