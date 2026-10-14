package com.acme.finance.closeops.consolidation.reservation;

import java.util.List;

/** A rule a primary consolidation reservation must pass. Check returns its problems, or none. */
public interface PrimaryConsolidationReservationRule {
    List<String> check(PrimaryConsolidationReservation item);
}
