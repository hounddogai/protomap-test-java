package com.acme.finance.fpna.planversion.reservation;

public record CapPlanVersionReservationAdjuster(double cap) implements PlanVersionReservationFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PlanVersionReservation item, double value) {
        return Math.min(value, cap);
    }
}
