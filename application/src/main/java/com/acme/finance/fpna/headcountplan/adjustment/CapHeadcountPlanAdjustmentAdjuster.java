package com.acme.finance.fpna.headcountplan.adjustment;

public record CapHeadcountPlanAdjustmentAdjuster(double cap) implements HeadcountPlanAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(HeadcountPlanAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
