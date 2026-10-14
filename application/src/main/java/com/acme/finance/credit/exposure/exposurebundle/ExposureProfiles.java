package com.acme.finance.credit.exposure.exposurebundle;

public final class ExposureProfiles {
    private ExposureProfiles() {}

    /** Starts a exposure profile in status planned. */
    public static ExposureProfile newExposureProfile(String code, String name) {
        return new ExposureProfile(code, name, 0.0, 0.0, "", 0, "", 0.0, "", ExposureProfileStatus.PLANNED);
    }
}
