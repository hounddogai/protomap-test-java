package com.acme.finance.spendctl.policybreach.metric;

import java.util.List;

/** A rule a policy breach reservation must pass. Check returns its problems, or none. */
public interface PolicyBreachReservationRule {
    List<String> check(PolicyBreachReservation item);
}
