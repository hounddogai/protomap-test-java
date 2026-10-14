package com.acme.finance.fpna.headcountplan.planledger;

public record CapHeadcountPlanPolicyAdjuster(double cap) implements HeadcountPlanPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(HeadcountPlanPolicy item, double value) {
        return Math.min(value, cap);
    }
}
