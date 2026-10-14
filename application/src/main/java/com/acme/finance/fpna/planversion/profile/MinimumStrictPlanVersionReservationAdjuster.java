package com.acme.finance.fpna.planversion.profile;

public record MinimumStrictPlanVersionReservationAdjuster(double minimum) implements StrictPlanVersionReservationStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictPlanVersionReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
