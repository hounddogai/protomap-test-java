package com.acme.finance.credit.exposure.overrideitem;

public final class ExposureOverrides {
    private ExposureOverrides() {}

    /** Starts a exposure override in status proposed. */
    public static ExposureOverride newExposureOverride(String code, String name) {
        return new ExposureOverride(code, name, false, "", 0.0, 0, ExposureOverrideStatus.PROPOSED);
    }
}
