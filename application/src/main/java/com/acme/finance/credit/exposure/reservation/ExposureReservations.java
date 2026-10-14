package com.acme.finance.credit.exposure.reservation;

public final class ExposureReservations {
    private ExposureReservations() {}

    /** Starts a exposure reservation in status proposed. */
    public static ExposureReservation newExposureReservation(String code, String name) {
        return new ExposureReservation(code, name, 0.0, "", "", ExposureReservationStatus.PROPOSED);
    }
}
