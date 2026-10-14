package com.acme.finance.leasing.renewal.policy;

public final class RenewalEstimates {
    private RenewalEstimates() {}

    /** Starts a renewal estimate in status idle. */
    public static RenewalEstimate newRenewalEstimate(String code, String name) {
        return new RenewalEstimate(code, name, "", false, 0, 0, "", RenewalEstimateStatus.IDLE);
    }
}
