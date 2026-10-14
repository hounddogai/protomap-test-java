package com.acme.finance.fpna.headcountplan.recorditem;

public record MinimumHeadcountPlanSlotAdjuster(double minimum) implements HeadcountPlanSlotStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(HeadcountPlanSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
