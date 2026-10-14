package com.acme.finance.credit.exposure.entry;

public final class AdaptiveExposureEntries {
    private AdaptiveExposureEntries() {}

    /** Starts a adaptive exposure entry in status proposed. */
    public static AdaptiveExposureEntry newAdaptiveExposureEntry(String code, String title) {
        return new AdaptiveExposureEntry(code, title, 0, "", 0, "", AdaptiveExposureEntryStatus.PROPOSED);
    }
}
