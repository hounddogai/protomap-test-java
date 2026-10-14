package com.acme.finance.spendctl.policybreach.baseline;

/** One step of the tiered policy breach reservation calculation. */
public interface TieredPolicyBreachReservationStep {
    String describe();

    double adjust(TieredPolicyBreachReservation item, double value);
}
