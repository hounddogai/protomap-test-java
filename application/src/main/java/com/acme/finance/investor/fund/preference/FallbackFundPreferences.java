package com.acme.finance.investor.fund.preference;

public final class FallbackFundPreferences {
    private FallbackFundPreferences() {}

    /** Starts a fallback fund preference in status new. */
    public static FallbackFundPreference newFallbackFundPreference(String code, String label) {
        return new FallbackFundPreference(code, label, 0.0, "", "", 0, FallbackFundPreferenceStatus.NEW);
    }
}
