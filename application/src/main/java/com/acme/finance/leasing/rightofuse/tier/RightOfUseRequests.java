package com.acme.finance.leasing.rightofuse.tier;

public final class RightOfUseRequests {
    private RightOfUseRequests() {}

    /** Starts a right of use request in status proposed. */
    public static RightOfUseRequest newRightOfUseRequest(String code, String name) {
        return new RightOfUseRequest(code, name, false, 0.0, 0.0, 0.0, 0, 0.0, RightOfUseRequestStatus.PROPOSED);
    }
}
