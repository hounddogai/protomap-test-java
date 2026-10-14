package com.acme.finance.credit.exposure.claim;

public final class ExposureQuotas {
    private ExposureQuotas() {}

    /** Starts a exposure quota in status new. */
    public static ExposureQuota newExposureQuota(String code, String label) {
        return new ExposureQuota(code, label, "", "", 0, 0.0, "", 0.0, 0, "", ExposureQuotaStatus.NEW);
    }
}
