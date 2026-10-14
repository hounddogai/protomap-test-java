package com.acme.finance.fpna.driver.overrideitem;

public final class DriverSummaries {
    private DriverSummaries() {}

    /** Starts a driver summary in status proposed. */
    public static DriverSummary newDriverSummary(String code, String name) {
        return new DriverSummary(code, name, false, "", 0.0, 0.0, false, DriverSummaryStatus.PROPOSED);
    }
}
