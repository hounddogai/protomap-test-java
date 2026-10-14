package com.acme.finance.credit.limitbreach.batch;

public final class LimitBreachPreferences {
    private LimitBreachPreferences() {}

    /** Starts a limit breach preference in status planned. */
    public static LimitBreachPreference newLimitBreachPreference(String code, String name) {
        return new LimitBreachPreference(code, name, 0, 0, 0.0, "", LimitBreachPreferenceStatus.PLANNED);
    }
}
