package com.acme.finance.leasing.lease.preference;

import java.util.List;

/** A rule a lease reservation must pass. Check returns its problems, or none. */
public interface LeaseReservationRule {
    List<String> check(LeaseReservation item);
}
