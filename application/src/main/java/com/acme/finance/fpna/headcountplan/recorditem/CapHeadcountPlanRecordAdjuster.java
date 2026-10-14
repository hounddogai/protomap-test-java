package com.acme.finance.fpna.headcountplan.recorditem;

public record CapHeadcountPlanRecordAdjuster(double cap) implements HeadcountPlanRecordFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(HeadcountPlanRecord item, double value) {
        return Math.min(value, cap);
    }
}
