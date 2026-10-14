package com.acme.finance.closeops.reconciliation.rule;

public record MinimumReconciliationReservationAdjuster(double minimum) implements ReconciliationReservationAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReconciliationReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
