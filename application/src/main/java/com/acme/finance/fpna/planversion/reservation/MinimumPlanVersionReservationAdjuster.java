package com.acme.finance.fpna.planversion.reservation;

public record MinimumPlanVersionReservationAdjuster(double minimum) implements PlanVersionReservationFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PlanVersionReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
