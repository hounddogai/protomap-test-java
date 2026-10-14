package com.acme.finance.credit.exposure.entry;

public final class TieredExposureQuotas {
    private TieredExposureQuotas() {}

    /** Starts a tiered exposure quota in status new. */
    public static TieredExposureQuota newTieredExposureQuota(String code, String label) {
        return new TieredExposureQuota(code, label, "", 0, 0, 0.0, "", TieredExposureQuotaStatus.NEW);
    }
}
