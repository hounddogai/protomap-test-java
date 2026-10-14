package com.acme.finance.leasing.renewal.reservation;

import java.util.List;

/** A rule a global renewal reservation must pass. Check returns its problems, or none. */
public interface GlobalRenewalReservationRule {
    List<String> check(GlobalRenewalReservation item);
}
