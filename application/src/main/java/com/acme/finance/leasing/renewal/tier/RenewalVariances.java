package com.acme.finance.leasing.renewal.tier;

public final class RenewalVariances {
    private RenewalVariances() {}

    /** Starts a renewal variance in status draft. */
    public static RenewalVariance newRenewalVariance(String code, String title) {
        return new RenewalVariance(code, title, "", 0.0, "", 0.0, 0.0, "", false, "", "", RenewalVarianceStatus.DRAFT);
    }
}
