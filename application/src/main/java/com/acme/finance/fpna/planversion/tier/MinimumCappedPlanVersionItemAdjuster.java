package com.acme.finance.fpna.planversion.tier;

public record MinimumCappedPlanVersionItemAdjuster(double minimum) implements CappedPlanVersionItemFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedPlanVersionItem item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
