package com.acme.finance.closeops.consolidation.cycle;

import java.util.List;

/** A rule a consolidation reservation must pass. Check returns its problems, or none. */
public interface ConsolidationReservationRule {
    List<String> check(ConsolidationReservation item);
}
