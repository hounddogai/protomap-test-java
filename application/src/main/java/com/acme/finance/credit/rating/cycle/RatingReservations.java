package com.acme.finance.credit.rating.cycle;

public final class RatingReservations {
    private RatingReservations() {}

    /** Starts a rating reservation in status idle. */
    public static RatingReservation newRatingReservation(String code, String title) {
        return new RatingReservation(code, title, "", "", 0.0, 0.0, "", RatingReservationStatus.IDLE);
    }
}
