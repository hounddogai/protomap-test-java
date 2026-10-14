package com.acme.finance.credit.covenant.rule;

import java.util.List;

/** A rule a global covenant reservation must pass. Check returns its problems, or none. */
public interface GlobalCovenantReservationRule {
    List<String> check(GlobalCovenantReservation item);
}
