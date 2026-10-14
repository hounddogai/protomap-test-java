package com.acme.finance.investor.distribution.distributionmanifest;

public final class DistributionEntries {
    private DistributionEntries() {}

    /** Starts a distribution entry in status new. */
    public static DistributionEntry newDistributionEntry(String code, String title) {
        return new DistributionEntry(code, title, "", 0, 0, "", 0, false, "", DistributionEntryStatus.NEW);
    }
}
