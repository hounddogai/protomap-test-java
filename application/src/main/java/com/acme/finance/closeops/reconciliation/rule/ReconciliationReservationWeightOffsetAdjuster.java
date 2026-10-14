package com.acme.finance.closeops.reconciliation.rule;

public record ReconciliationReservationWeightOffsetAdjuster(
        double weight) implements ReconciliationReservationAdjuster {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(ReconciliationReservation item, double value) {
        return value + item.getWeight() * weight;
    }
}
