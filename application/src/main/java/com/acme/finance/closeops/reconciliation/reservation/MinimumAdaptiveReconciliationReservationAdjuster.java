package com.acme.finance.closeops.reconciliation.reservation;

public record MinimumAdaptiveReconciliationReservationAdjuster(
        double minimum) implements AdaptiveReconciliationReservationAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveReconciliationReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
