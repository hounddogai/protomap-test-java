package com.acme.finance.leasing.rightofuse.request;

public final class PendingRightOfUseRequests {
    private PendingRightOfUseRequests() {}

    /** Starts a pending right of use request in status created. */
    public static PendingRightOfUseRequest newPendingRightOfUseRequest(String code, String title) {
        return new PendingRightOfUseRequest(
                code,
                title,
                "",
                false,
                "",
                false,
                0,
                PendingRightOfUseRequestStatus.CREATED);
    }
}
