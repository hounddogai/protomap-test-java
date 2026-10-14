package com.acme.finance.closeops.reconciliation.reservation;

public record PercentAdaptiveReconciliationReservationAdjuster(
        double percent) implements AdaptiveReconciliationReservationAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveReconciliationReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
