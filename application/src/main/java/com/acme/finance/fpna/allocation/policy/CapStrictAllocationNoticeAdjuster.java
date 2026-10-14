package com.acme.finance.fpna.allocation.policy;

public record CapStrictAllocationNoticeAdjuster(double cap) implements StrictAllocationNoticeModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictAllocationNotice item, double value) {
        return Math.min(value, cap);
    }
}
