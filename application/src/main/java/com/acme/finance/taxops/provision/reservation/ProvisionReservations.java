package com.acme.finance.taxops.provision.reservation;

import java.util.HashMap;

public final class ProvisionReservations {
    private ProvisionReservations() {}

    /** Starts a provision reservation in status requested. */
    public static ProvisionReservation newProvisionReservation(String code, String label) {
        return new ProvisionReservation(
                code,
                label,
                0,
                0.0,
                "",
                "",
                "",
                0,
                new HashMap<>(),
                ProvisionReservationStatus.REQUESTED);
    }
}
