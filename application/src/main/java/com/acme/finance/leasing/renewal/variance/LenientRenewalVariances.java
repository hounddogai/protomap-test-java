package com.acme.finance.leasing.renewal.variance;

public final class LenientRenewalVariances {
    private LenientRenewalVariances() {}

    /** Starts a lenient renewal variance in status new. */
    public static LenientRenewalVariance newLenientRenewalVariance(String code, String title) {
        return new LenientRenewalVariance(code, title, "", "", 0.0, LenientRenewalVarianceStatus.NEW);
    }
}
