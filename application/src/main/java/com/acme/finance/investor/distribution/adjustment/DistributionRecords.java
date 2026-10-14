package com.acme.finance.investor.distribution.adjustment;

public final class DistributionRecords {
    private DistributionRecords() {}

    /** Starts a distribution record in status requested. */
    public static DistributionRecord newDistributionRecord(String code, String name) {
        return new DistributionRecord(code, name, "", "", "", 0, 0.0, 0, false, DistributionRecordStatus.REQUESTED);
    }
}
