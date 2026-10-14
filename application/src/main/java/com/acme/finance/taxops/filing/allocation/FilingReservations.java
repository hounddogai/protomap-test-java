package com.acme.finance.taxops.filing.allocation;

public final class FilingReservations {
    private FilingReservations() {}

    /** Starts a filing reservation in status created. */
    public static FilingReservation newFilingReservation(String code, String label) {
        return new FilingReservation(
                code,
                label,
                0,
                false,
                0.0,
                0.0,
                0.0,
                "",
                0.0,
                false,
                FilingReservationStatus.CREATED);
    }
}
