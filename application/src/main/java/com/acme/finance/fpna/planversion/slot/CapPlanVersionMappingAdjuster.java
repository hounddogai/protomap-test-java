package com.acme.finance.fpna.planversion.slot;

public record CapPlanVersionMappingAdjuster(double cap) implements PlanVersionMappingModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PlanVersionMapping item, double value) {
        return Math.min(value, cap);
    }
}
