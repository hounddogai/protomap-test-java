package com.acme.finance.fpna.headcountplan.target;

public record MinimumHeadcountPlanRollupAdjuster(double minimum) implements HeadcountPlanRollupModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(HeadcountPlanRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
