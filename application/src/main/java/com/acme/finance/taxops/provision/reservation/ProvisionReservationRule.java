package com.acme.finance.taxops.provision.reservation;

import java.util.List;

/** A rule a provision reservation must pass. Check returns its problems, or none. */
public interface ProvisionReservationRule {
    List<String> check(ProvisionReservation item);
}
