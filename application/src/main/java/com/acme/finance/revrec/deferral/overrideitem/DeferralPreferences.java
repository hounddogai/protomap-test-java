package com.acme.finance.revrec.deferral.overrideitem;

public final class DeferralPreferences {
    private DeferralPreferences() {}

    /** Starts a deferral preference in status planned. */
    public static DeferralPreference newDeferralPreference(String code, String label) {
        return new DeferralPreference(code, label, 0.0, "", 0.0, "", 0, 0.0, DeferralPreferenceStatus.PLANNED);
    }
}
