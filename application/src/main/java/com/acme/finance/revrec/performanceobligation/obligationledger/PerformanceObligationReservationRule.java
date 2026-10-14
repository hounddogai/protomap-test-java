package com.acme.finance.revrec.performanceobligation.obligationledger;

import java.util.List;

/** A rule a performance obligation reservation must pass. Check returns its problems, or none. */
public interface PerformanceObligationReservationRule {
    List<String> check(PerformanceObligationReservation item);
}
