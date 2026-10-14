package com.acme.finance.taxops.provision.summary;

public final class StrictProvisionSummaries {
    private StrictProvisionSummaries() {}

    /** Starts a strict provision summary in status open. */
    public static StrictProvisionSummary newStrictProvisionSummary(String code, String name) {
        return new StrictProvisionSummary(
                code,
                name,
                0,
                "",
                0,
                0.0,
                0,
                0,
                "",
                "",
                "",
                StrictProvisionSummaryStatus.OPEN);
    }
}
