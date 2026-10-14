package com.acme.finance.closeops.accrual.summary;

import java.util.List;

/** A rule a accrual reservation must pass. Check returns its problems, or none. */
public interface AccrualReservationRule {
    List<String> check(AccrualReservation item);
}
