package com.acme.finance.credit.exposure.group;

public final class ExposureMappings {
    private ExposureMappings() {}

    /** Starts a exposure mapping in status created. */
    public static ExposureMapping newExposureMapping(String code, String title) {
        return new ExposureMapping(code, title, "", "", false, 0, "", 0, ExposureMappingStatus.CREATED);
    }
}
