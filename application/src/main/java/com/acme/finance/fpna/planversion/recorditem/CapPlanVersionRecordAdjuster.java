package com.acme.finance.fpna.planversion.recorditem;

public record CapPlanVersionRecordAdjuster(double cap) implements PlanVersionRecordAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PlanVersionRecord item, double value) {
        return Math.min(value, cap);
    }
}
