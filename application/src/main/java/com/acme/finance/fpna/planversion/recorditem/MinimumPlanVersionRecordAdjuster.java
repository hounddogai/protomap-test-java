package com.acme.finance.fpna.planversion.recorditem;

public record MinimumPlanVersionRecordAdjuster(double minimum) implements PlanVersionRecordAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PlanVersionRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
