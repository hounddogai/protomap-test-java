package com.acme.finance.credit.covenant.target;

import java.util.List;

/** A rule a covenant reservation must pass. Check returns its problems, or none. */
public interface CovenantReservationRule {
    List<String> check(CovenantReservation item);
}
