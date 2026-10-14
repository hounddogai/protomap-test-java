package com.acme.finance.fpna.planversion.profile;

public record StrictPlanVersionReservationVersionOffsetAdjuster(
        double weight) implements StrictPlanVersionReservationStep {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(StrictPlanVersionReservation item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
