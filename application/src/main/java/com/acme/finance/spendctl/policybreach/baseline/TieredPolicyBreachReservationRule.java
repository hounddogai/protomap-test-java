package com.acme.finance.spendctl.policybreach.baseline;

import java.util.List;

/** A rule a tiered policy breach reservation must pass. Check returns its problems, or none. */
public interface TieredPolicyBreachReservationRule {
    List<String> check(TieredPolicyBreachReservation item);
}
