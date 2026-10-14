package com.acme.finance.credit.exposure.exposuresegment;

public final class GlobalExposureEntries {
    private GlobalExposureEntries() {}

    /** Starts a global exposure entry in status idle. */
    public static GlobalExposureEntry newGlobalExposureEntry(String code, String name) {
        return new GlobalExposureEntry(code, name, "", 0, 0.0, 0.0, false, GlobalExposureEntryStatus.IDLE);
    }
}
