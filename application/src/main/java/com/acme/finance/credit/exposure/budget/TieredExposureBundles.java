package com.acme.finance.credit.exposure.budget;

public final class TieredExposureBundles {
    private TieredExposureBundles() {}

    /** Starts a tiered exposure bundle in status draft. */
    public static TieredExposureBundle newTieredExposureBundle(String code, String name) {
        return new TieredExposureBundle(code, name, "", "", "", "", 0, TieredExposureBundleStatus.DRAFT);
    }
}
