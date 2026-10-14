package com.acme.finance.fpna.planversion.allocation;

public record CapPendingPlanVersionItemAdjuster(double cap) implements PendingPlanVersionItemAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingPlanVersionItem item, double value) {
        return Math.min(value, cap);
    }
}
