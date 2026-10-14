package com.acme.finance.fpna.headcountplan.recorditem;

public record MinimumHeadcountPlanSnapshotAdjuster(double minimum) implements HeadcountPlanSnapshotFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(HeadcountPlanSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
