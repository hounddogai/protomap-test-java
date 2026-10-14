package com.acme.finance.fpna.driver.driveragreement;

public final class RollingDriverSummaries {
    private RollingDriverSummaries() {}

    /** Starts a rolling driver summary in status requested. */
    public static RollingDriverSummary newRollingDriverSummary(String code, String label) {
        return new RollingDriverSummary(code, label, "", 0.0, 0, 0, "", RollingDriverSummaryStatus.REQUESTED);
    }
}
