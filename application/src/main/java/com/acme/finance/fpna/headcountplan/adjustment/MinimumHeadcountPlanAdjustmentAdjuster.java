package com.acme.finance.fpna.headcountplan.adjustment;

public record MinimumHeadcountPlanAdjustmentAdjuster(double minimum) implements HeadcountPlanAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(HeadcountPlanAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
