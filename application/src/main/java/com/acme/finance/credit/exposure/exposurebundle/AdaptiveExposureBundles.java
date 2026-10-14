package com.acme.finance.credit.exposure.exposurebundle;

public final class AdaptiveExposureBundles {
    private AdaptiveExposureBundles() {}

    /** Starts a adaptive exposure bundle in status created. */
    public static AdaptiveExposureBundle newAdaptiveExposureBundle(String code, String title) {
        return new AdaptiveExposureBundle(code, title, 0.0, 0, 0, "", "", AdaptiveExposureBundleStatus.CREATED);
    }
}
