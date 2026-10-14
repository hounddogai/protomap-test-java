package com.acme.finance.fpna.headcountplan.target;

public record MinimumFallbackHeadcountPlanSlotAdjuster(double minimum) implements FallbackHeadcountPlanSlotFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackHeadcountPlanSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
