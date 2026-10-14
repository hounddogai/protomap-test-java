package com.acme.finance.leasing.rightofuse.exception;

public final class ScheduledRightOfUseRequests {
    private ScheduledRightOfUseRequests() {}

    /** Starts a scheduled right of use request in status idle. */
    public static ScheduledRightOfUseRequest newScheduledRightOfUseRequest(String code, String label) {
        return new ScheduledRightOfUseRequest(code, label, "", 0.0, "", "", ScheduledRightOfUseRequestStatus.IDLE);
    }
}
