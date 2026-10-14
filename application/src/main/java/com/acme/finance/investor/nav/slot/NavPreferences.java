package com.acme.finance.investor.nav.slot;

import java.util.HashMap;

public final class NavPreferences {
    private NavPreferences() {}

    /** Starts a nav preference in status open. */
    public static NavPreference newNavPreference(String code, String label) {
        return new NavPreference(code, label, "", "", 0, new HashMap<>(), 0.0, 0, 0, NavPreferenceStatus.OPEN);
    }
}
