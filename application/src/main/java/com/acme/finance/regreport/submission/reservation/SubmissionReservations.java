package com.acme.finance.regreport.submission.reservation;

import java.util.HashMap;

public final class SubmissionReservations {
    private SubmissionReservations() {}

    /** Starts a submission reservation in status proposed. */
    public static SubmissionReservation newSubmissionReservation(String code, String name) {
        return new SubmissionReservation(
                code,
                name,
                "",
                "",
                "",
                "",
                0,
                "",
                new HashMap<>(),
                "",
                "",
                SubmissionReservationStatus.PROPOSED);
    }
}
