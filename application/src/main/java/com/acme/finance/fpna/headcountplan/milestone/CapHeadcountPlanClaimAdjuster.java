package com.acme.finance.fpna.headcountplan.milestone;

public record CapHeadcountPlanClaimAdjuster(double cap) implements HeadcountPlanClaimAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(HeadcountPlanClaim item, double value) {
        return Math.min(value, cap);
    }
}
