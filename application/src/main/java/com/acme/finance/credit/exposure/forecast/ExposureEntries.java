package com.acme.finance.credit.exposure.forecast;

public final class ExposureEntries {
    private ExposureEntries() {}

    /** Starts a exposure entry in status requested. */
    public static ExposureEntry newExposureEntry(String code, String name) {
        return new ExposureEntry(code, name, "", "", "", 0, 0.0, 0, 0, "", "", ExposureEntryStatus.REQUESTED);
    }
}
