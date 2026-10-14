package com.acme.finance.closeops.consolidation.consolidationprofile;

public final class RegionalConsolidationPreferences {
    private RegionalConsolidationPreferences() {}

    /** Starts a regional consolidation preference in status new. */
    public static RegionalConsolidationPreference newRegionalConsolidationPreference(String code, String title) {
        return new RegionalConsolidationPreference(
                code,
                title,
                0.0,
                "",
                "",
                0,
                0.0,
                0,
                RegionalConsolidationPreferenceStatus.NEW);
    }
}
