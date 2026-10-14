package com.acme.finance.revrec.deferral.reservation;

public record DeferralReservationEndsAtOffsetAdjuster(double weight) implements DeferralReservationStep {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(DeferralReservation item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
