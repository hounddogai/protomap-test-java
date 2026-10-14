package com.acme.finance.taxops.provision.preference;

public final class RollingProvisionSummaries {
    private RollingProvisionSummaries() {}

    /** Starts a rolling provision summary in status requested. */
    public static RollingProvisionSummary newRollingProvisionSummary(String code, String name) {
        return new RollingProvisionSummary(
                code,
                name,
                false,
                "",
                "",
                0,
                "",
                "",
                0,
                0,
                RollingProvisionSummaryStatus.REQUESTED);
    }
}
