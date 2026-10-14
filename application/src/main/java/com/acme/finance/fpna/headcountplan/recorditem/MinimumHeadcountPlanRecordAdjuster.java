package com.acme.finance.fpna.headcountplan.recorditem;

public record MinimumHeadcountPlanRecordAdjuster(double minimum) implements HeadcountPlanRecordFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(HeadcountPlanRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
