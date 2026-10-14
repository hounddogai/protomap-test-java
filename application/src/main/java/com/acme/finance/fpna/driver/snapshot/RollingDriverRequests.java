package com.acme.finance.fpna.driver.snapshot;

public final class RollingDriverRequests {
    private RollingDriverRequests() {}

    /** Starts a rolling driver request in status idle. */
    public static RollingDriverRequest newRollingDriverRequest(String code, String title) {
        return new RollingDriverRequest(code, title, 0.0, 0, 0, 0, "", "", 0, "", RollingDriverRequestStatus.IDLE);
    }
}
