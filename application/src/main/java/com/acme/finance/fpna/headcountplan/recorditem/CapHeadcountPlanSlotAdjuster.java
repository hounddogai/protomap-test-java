package com.acme.finance.fpna.headcountplan.recorditem;

public record CapHeadcountPlanSlotAdjuster(double cap) implements HeadcountPlanSlotStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(HeadcountPlanSlot item, double value) {
        return Math.min(value, cap);
    }
}
