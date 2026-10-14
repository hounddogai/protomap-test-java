package com.acme.finance.closeops.reconciliation.rule;

import java.util.List;

/** A rule a reconciliation reservation must pass. Check returns its problems, or none. */
public interface ReconciliationReservationRule {
    List<String> check(ReconciliationReservation item);
}
