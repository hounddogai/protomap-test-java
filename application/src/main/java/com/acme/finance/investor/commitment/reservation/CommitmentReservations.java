package com.acme.finance.investor.commitment.reservation;

public final class CommitmentReservations {
    private CommitmentReservations() {}

    /** Starts a commitment reservation in status requested. */
    public static CommitmentReservation newCommitmentReservation(String code, String title) {
        return new CommitmentReservation(code, title, 0.0, 0, 0.0, 0, false, CommitmentReservationStatus.REQUESTED);
    }
}
