package com.acme.finance.fpna.headcountplan.draft;

public record MinimumRegionalHeadcountPlanGroupAdjuster(double minimum) implements RegionalHeadcountPlanGroupFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalHeadcountPlanGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
