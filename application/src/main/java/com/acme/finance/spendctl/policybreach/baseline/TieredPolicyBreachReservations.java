package com.acme.finance.spendctl.policybreach.baseline;

public final class TieredPolicyBreachReservations {
    private TieredPolicyBreachReservations() {}

    /** Starts a tiered policy breach reservation in status created. */
    public static TieredPolicyBreachReservation newTieredPolicyBreachReservation(String code, String label) {
        return new TieredPolicyBreachReservation(
                code,
                label,
                false,
                "",
                0.0,
                0,
                0,
                0,
                "",
                0,
                0,
                TieredPolicyBreachReservationStatus.CREATED);
    }
}
