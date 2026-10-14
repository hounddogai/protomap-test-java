package com.acme.finance.credit.rating.agreement;

public final class PendingRatingRequests {
    private PendingRatingRequests() {}

    /** Starts a pending rating request in status proposed. */
    public static PendingRatingRequest newPendingRatingRequest(String code, String name) {
        return new PendingRatingRequest(code, name, "", 0, "", 0, "", 0.0, PendingRatingRequestStatus.PROPOSED);
    }
}
