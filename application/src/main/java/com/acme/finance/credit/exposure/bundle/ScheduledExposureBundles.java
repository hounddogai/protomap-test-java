package com.acme.finance.credit.exposure.bundle;

public final class ScheduledExposureBundles {
    private ScheduledExposureBundles() {}

    /** Starts a scheduled exposure bundle in status proposed. */
    public static ScheduledExposureBundle newScheduledExposureBundle(String code, String name) {
        return new ScheduledExposureBundle(code, name, 0.0, 0.0, 0.0, 0, ScheduledExposureBundleStatus.PROPOSED);
    }
}
