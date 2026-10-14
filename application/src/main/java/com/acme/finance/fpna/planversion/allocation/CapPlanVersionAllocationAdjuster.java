package com.acme.finance.fpna.planversion.allocation;

public record CapPlanVersionAllocationAdjuster(double cap) implements PlanVersionAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PlanVersionAllocation item, double value) {
        return Math.min(value, cap);
    }
}
