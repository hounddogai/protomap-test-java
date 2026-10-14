package com.acme.finance.fpna.headcountplan.target;

public record CapFallbackHeadcountPlanSlotAdjuster(double cap) implements FallbackHeadcountPlanSlotFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackHeadcountPlanSlot item, double value) {
        return Math.min(value, cap);
    }
}
