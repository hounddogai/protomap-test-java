package com.acme.finance.fpna.headcountplan.milestone;

public record MinimumHeadcountPlanClaimAdjuster(double minimum) implements HeadcountPlanClaimAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(HeadcountPlanClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
