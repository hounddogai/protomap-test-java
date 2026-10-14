package com.acme.finance.closeops.reconciliation.rule;

public record CapReconciliationReservationAdjuster(double cap) implements ReconciliationReservationAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReconciliationReservation item, double value) {
        return Math.min(value, cap);
    }
}
