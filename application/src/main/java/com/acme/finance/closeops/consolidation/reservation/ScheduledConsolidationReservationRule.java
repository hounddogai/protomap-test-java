package com.acme.finance.closeops.consolidation.reservation;

import java.util.List;

/** A rule a scheduled consolidation reservation must pass. Check returns its problems, or none. */
public interface ScheduledConsolidationReservationRule {
    List<String> check(ScheduledConsolidationReservation item);
}
