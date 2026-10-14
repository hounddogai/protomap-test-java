package com.acme.finance.credit.exposure.budget;

public final class ExposureRequests {
    private ExposureRequests() {}

    /** Starts a exposure request in status new. */
    public static ExposureRequest newExposureRequest(String code, String label) {
        return new ExposureRequest(code, label, false, "", "", 0, false, "", 0.0, 0, ExposureRequestStatus.NEW);
    }
}
