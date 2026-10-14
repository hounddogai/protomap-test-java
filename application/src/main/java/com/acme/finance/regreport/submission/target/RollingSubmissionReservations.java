package com.acme.finance.regreport.submission.target;

public final class RollingSubmissionReservations {
    private RollingSubmissionReservations() {}

    /** Starts a rolling submission reservation in status created. */
    public static RollingSubmissionReservation newRollingSubmissionReservation(String code, String label) {
        return new RollingSubmissionReservation(
                code,
                label,
                0,
                "",
                "",
                0.0,
                0.0,
                0,
                0,
                "",
                0.0,
                RollingSubmissionReservationStatus.CREATED);
    }
}
