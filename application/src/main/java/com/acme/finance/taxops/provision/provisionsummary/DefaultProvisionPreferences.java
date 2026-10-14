package com.acme.finance.taxops.provision.provisionsummary;

public final class DefaultProvisionPreferences {
    private DefaultProvisionPreferences() {}

    /** Starts a default provision preference in status draft. */
    public static DefaultProvisionPreference newDefaultProvisionPreference(String code, String name) {
        return new DefaultProvisionPreference(code, name, 0, 0, 0, 0.0, 0.0, DefaultProvisionPreferenceStatus.DRAFT);
    }
}
