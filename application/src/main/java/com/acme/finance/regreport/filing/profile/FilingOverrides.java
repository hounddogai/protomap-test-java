package com.acme.finance.regreport.filing.profile;

public final class FilingOverrides {
    private FilingOverrides() {}

    /** Starts a filing override in status requested. */
    public static FilingOverride newFilingOverride(String code, String name) {
        return new FilingOverride(code, name, 0.0, 0, 0.0, 0, FilingOverrideStatus.REQUESTED);
    }
}
