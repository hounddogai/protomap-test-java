package com.acme.finance.cashmgmt.cashposition.request;

public final class PendingCashPositionRequests {
    private PendingCashPositionRequests() {}

    /** Starts a pending cash position request in status planned. */
    public static PendingCashPositionRequest newPendingCashPositionRequest(String code, String name) {
        return new PendingCashPositionRequest(
                code,
                name,
                0.0,
                "",
                "",
                0,
                "",
                0,
                0.0,
                0.0,
                PendingCashPositionRequestStatus.PLANNED);
    }
}
