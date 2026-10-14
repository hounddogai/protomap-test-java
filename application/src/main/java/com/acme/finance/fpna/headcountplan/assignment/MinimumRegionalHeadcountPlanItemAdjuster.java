package com.acme.finance.fpna.headcountplan.assignment;

public record MinimumRegionalHeadcountPlanItemAdjuster(double minimum) implements RegionalHeadcountPlanItemStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalHeadcountPlanItem item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
