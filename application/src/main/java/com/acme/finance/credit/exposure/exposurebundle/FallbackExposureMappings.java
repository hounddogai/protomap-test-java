package com.acme.finance.credit.exposure.exposurebundle;

public final class FallbackExposureMappings {
    private FallbackExposureMappings() {}

    /** Starts a fallback exposure mapping in status requested. */
    public static FallbackExposureMapping newFallbackExposureMapping(String code, String name) {
        return new FallbackExposureMapping(code, name, 0, 0, 0.0, 0.0, "", "", FallbackExposureMappingStatus.REQUESTED);
    }
}
