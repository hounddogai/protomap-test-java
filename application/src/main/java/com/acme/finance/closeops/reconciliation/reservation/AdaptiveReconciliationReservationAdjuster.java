package com.acme.finance.closeops.reconciliation.reservation;

/** One step of the adaptive reconciliation reservation calculation. */
public interface AdaptiveReconciliationReservationAdjuster {
    String describe();

    double adjust(AdaptiveReconciliationReservation item, double value);
}
