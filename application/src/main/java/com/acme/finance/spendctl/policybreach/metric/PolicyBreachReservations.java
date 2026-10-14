package com.acme.finance.spendctl.policybreach.metric;

public final class PolicyBreachReservations {
    private PolicyBreachReservations() {}

    /** Starts a policy breach reservation in status idle. */
    public static PolicyBreachReservation newPolicyBreachReservation(String code, String label) {
        return new PolicyBreachReservation(
                code,
                label,
                0,
                0.0,
                "",
                false,
                0.0,
                0.0,
                0,
                PolicyBreachReservationStatus.IDLE);
    }
}
