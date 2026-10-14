package com.acme.finance.credit.exposure.overrideitem;

public final class LegacyExposureVariances {
    private LegacyExposureVariances() {}

    /** Starts a legacy exposure variance in status created. */
    public static LegacyExposureVariance newLegacyExposureVariance(String code, String name) {
        return new LegacyExposureVariance(code, name, false, 0, 0, "", 0, 0.0, 0, LegacyExposureVarianceStatus.CREATED);
    }
}
