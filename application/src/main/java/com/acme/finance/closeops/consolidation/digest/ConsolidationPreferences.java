package com.acme.finance.closeops.consolidation.digest;

public final class ConsolidationPreferences {
    private ConsolidationPreferences() {}

    /** Starts a consolidation preference in status proposed. */
    public static ConsolidationPreference newConsolidationPreference(String code, String name) {
        return new ConsolidationPreference(
                code,
                name,
                0.0,
                "",
                0,
                0.0,
                "",
                0,
                0.0,
                ConsolidationPreferenceStatus.PROPOSED);
    }
}
