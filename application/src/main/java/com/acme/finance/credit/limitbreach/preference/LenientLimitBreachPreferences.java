package com.acme.finance.credit.limitbreach.preference;

public final class LenientLimitBreachPreferences {
    private LenientLimitBreachPreferences() {}

    /** Starts a lenient limit breach preference in status idle. */
    public static LenientLimitBreachPreference newLenientLimitBreachPreference(String code, String label) {
        return new LenientLimitBreachPreference(code, label, 0, "", 0, 0, LenientLimitBreachPreferenceStatus.IDLE);
    }
}
