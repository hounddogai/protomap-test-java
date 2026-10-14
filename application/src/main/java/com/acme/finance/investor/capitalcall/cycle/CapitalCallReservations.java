package com.acme.finance.investor.capitalcall.cycle;

public final class CapitalCallReservations {
    private CapitalCallReservations() {}

    /** Starts a capital call reservation in status planned. */
    public static CapitalCallReservation newCapitalCallReservation(String code, String title) {
        return new CapitalCallReservation(code, title, 0, 0, false, "", CapitalCallReservationStatus.PLANNED);
    }
}
