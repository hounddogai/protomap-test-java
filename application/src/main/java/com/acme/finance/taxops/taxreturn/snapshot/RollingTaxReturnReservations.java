package com.acme.finance.taxops.taxreturn.snapshot;

public final class RollingTaxReturnReservations {
    private RollingTaxReturnReservations() {}

    /** Starts a rolling tax return reservation in status planned. */
    public static RollingTaxReturnReservation newRollingTaxReturnReservation(String code, String name) {
        return new RollingTaxReturnReservation(code, name, "", 0.0, "", "", RollingTaxReturnReservationStatus.PLANNED);
    }
}
