package com.acme.finance.credit.exposure.defaultexposurebundle;

public final class LegacyExposureBundles {
    private LegacyExposureBundles() {}

    /** Starts a legacy exposure bundle in status idle. */
    public static LegacyExposureBundle newLegacyExposureBundle(String code, String name) {
        return new LegacyExposureBundle(code, name, 0, 0.0, "", "", "", 0, "", LegacyExposureBundleStatus.IDLE);
    }
}
