package com.acme.finance.taxops.provision.recorditem;

public final class ProvisionSummaries {
    private ProvisionSummaries() {}

    /** Starts a provision summary in status proposed. */
    public static ProvisionSummary newProvisionSummary(String code, String title) {
        return new ProvisionSummary(code, title, 0.0, "", "", false, 0, ProvisionSummaryStatus.PROPOSED);
    }
}
