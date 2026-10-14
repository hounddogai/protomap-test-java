package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.List;

/** A rule a statutory return reservation must pass. Check returns its problems, or none. */
public interface StatutoryReturnReservationRule {
    List<String> check(StatutoryReturnReservation item);
}
