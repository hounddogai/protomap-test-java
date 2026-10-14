package com.acme.finance.fpna.driver.request;

public final class DriverRequests {
    private DriverRequests() {}

    /** Starts a driver request in status idle. */
    public static DriverRequest newDriverRequest(String code, String label) {
        return new DriverRequest(code, label, 0.0, "", "", 0.0, 0, 0, 0.0, "", DriverRequestStatus.IDLE);
    }
}
