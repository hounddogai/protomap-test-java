package com.acme.finance.taxops.taxlot.plan;

import java.util.List;

/** A rule a scheduled tax lot reservation must pass. Check returns its problems, or none. */
public interface ScheduledTaxLotReservationRule {
    List<String> check(ScheduledTaxLotReservation item);
}
