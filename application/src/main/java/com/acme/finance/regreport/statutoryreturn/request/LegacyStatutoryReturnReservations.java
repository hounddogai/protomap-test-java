package com.acme.finance.regreport.statutoryreturn.request;

import java.util.ArrayList;

public final class LegacyStatutoryReturnReservations {
    private LegacyStatutoryReturnReservations() {}

    /** Starts a legacy statutory return reservation in status requested. */
    public static LegacyStatutoryReturnReservation newLegacyStatutoryReturnReservation(String code, String name) {
        return new LegacyStatutoryReturnReservation(
                code,
                name,
                "",
                0.0,
                0.0,
                new ArrayList<>(),
                0.0,
                "",
                0.0,
                0,
                LegacyStatutoryReturnReservationStatus.REQUESTED);
    }
}
