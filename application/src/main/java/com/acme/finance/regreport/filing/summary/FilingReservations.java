package com.acme.finance.regreport.filing.summary;

public final class FilingReservations {
    private FilingReservations() {}

    /** Starts a filing reservation in status proposed. */
    public static FilingReservation newFilingReservation(String code, String title) {
        return new FilingReservation(code, title, 0, "", false, 0.0, "", 0, "", FilingReservationStatus.PROPOSED);
    }
}
