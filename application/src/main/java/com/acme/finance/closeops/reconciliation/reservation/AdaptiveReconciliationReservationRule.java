package com.acme.finance.closeops.reconciliation.reservation;

import java.util.List;

/** A rule a adaptive reconciliation reservation must pass. Check returns its problems, or none. */
public interface AdaptiveReconciliationReservationRule {
    List<String> check(AdaptiveReconciliationReservation item);
}
