package com.acme.finance.credit.exposure.allocation;

public final class GlobalExposureMappings {
    private GlobalExposureMappings() {}

    /** Starts a global exposure mapping in status idle. */
    public static GlobalExposureMapping newGlobalExposureMapping(String code, String name) {
        return new GlobalExposureMapping(code, name, false, 0.0, 0.0, "", "", 0, GlobalExposureMappingStatus.IDLE);
    }
}
