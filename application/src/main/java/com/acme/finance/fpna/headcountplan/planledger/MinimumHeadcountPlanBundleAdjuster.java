package com.acme.finance.fpna.headcountplan.planledger;

public record MinimumHeadcountPlanBundleAdjuster(double minimum) implements HeadcountPlanBundleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(HeadcountPlanBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
