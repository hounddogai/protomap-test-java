package com.acme.finance.regreport.submission.reservation;

/** Where a submission reservation is in its life cycle. */
public enum SubmissionReservationStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SubmissionReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
