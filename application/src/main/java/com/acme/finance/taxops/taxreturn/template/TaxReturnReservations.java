package com.acme.finance.taxops.taxreturn.template;

import java.util.HashMap;

public final class TaxReturnReservations {
    private TaxReturnReservations() {}

    /** Starts a tax return reservation in status new. */
    public static TaxReturnReservation newTaxReturnReservation(String code, String name) {
        return new TaxReturnReservation(
                code,
                name,
                0,
                0,
                0.0,
                new HashMap<>(),
                0.0,
                0.0,
                false,
                TaxReturnReservationStatus.NEW);
    }
}
