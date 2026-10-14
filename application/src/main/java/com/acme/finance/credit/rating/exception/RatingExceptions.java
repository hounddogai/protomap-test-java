package com.acme.finance.credit.rating.exception;

public final class RatingExceptions {
    private RatingExceptions() {}

    /** Starts a rating exception in status open. */
    public static RatingException newRatingException(String code, String name) {
        return new RatingException(code, name, 0, 0, false, 0, "", 0.0, 0.0, "", RatingExceptionStatus.OPEN);
    }
}
