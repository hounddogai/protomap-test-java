package com.acme.finance.revrec.standaloneprice.preference;

public final class StandalonePricePreferences {
    private StandalonePricePreferences() {}

    /** Starts a standalone price preference in status planned. */
    public static StandalonePricePreference newStandalonePricePreference(String code, String name) {
        return new StandalonePricePreference(
                code,
                name,
                "",
                0.0,
                "",
                0,
                0.0,
                0.0,
                "",
                StandalonePricePreferenceStatus.PLANNED);
    }
}
