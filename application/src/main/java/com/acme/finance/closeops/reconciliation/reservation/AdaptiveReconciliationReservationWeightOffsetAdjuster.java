package com.acme.finance.closeops.reconciliation.reservation;

public record AdaptiveReconciliationReservationWeightOffsetAdjuster(
        double weight) implements AdaptiveReconciliationReservationAdjuster {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(AdaptiveReconciliationReservation item, double value) {
        return value + item.getWeight() * weight;
    }
}
