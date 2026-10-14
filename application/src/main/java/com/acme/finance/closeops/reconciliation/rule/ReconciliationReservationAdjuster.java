package com.acme.finance.closeops.reconciliation.rule;

/** One step of the reconciliation reservation calculation. */
public interface ReconciliationReservationAdjuster {
    String describe();

    double adjust(ReconciliationReservation item, double value);
}
