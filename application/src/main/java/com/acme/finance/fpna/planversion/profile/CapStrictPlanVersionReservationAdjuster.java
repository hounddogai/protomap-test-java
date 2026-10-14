package com.acme.finance.fpna.planversion.profile;

public record CapStrictPlanVersionReservationAdjuster(double cap) implements StrictPlanVersionReservationStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictPlanVersionReservation item, double value) {
        return Math.min(value, cap);
    }
}
