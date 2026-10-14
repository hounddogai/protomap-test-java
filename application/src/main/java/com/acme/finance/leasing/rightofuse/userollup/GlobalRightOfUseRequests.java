package com.acme.finance.leasing.rightofuse.userollup;

public final class GlobalRightOfUseRequests {
    private GlobalRightOfUseRequests() {}

    /** Starts a global right of use request in status planned. */
    public static GlobalRightOfUseRequest newGlobalRightOfUseRequest(String code, String label) {
        return new GlobalRightOfUseRequest(
                code,
                label,
                0,
                "",
                "",
                "",
                "",
                "",
                "",
                GlobalRightOfUseRequestStatus.PLANNED);
    }
}
