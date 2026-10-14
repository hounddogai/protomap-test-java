package com.acme.finance.leasing.lease.manifest;

public final class TieredLeaseEstimates {
    private TieredLeaseEstimates() {}

    /** Starts a tiered lease estimate in status open. */
    public static TieredLeaseEstimate newTieredLeaseEstimate(String code, String title) {
        return new TieredLeaseEstimate(code, title, 0, "", "", false, 0.0, 0, TieredLeaseEstimateStatus.OPEN);
    }
}
