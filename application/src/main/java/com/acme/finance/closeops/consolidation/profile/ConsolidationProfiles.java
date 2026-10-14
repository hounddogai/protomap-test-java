package com.acme.finance.closeops.consolidation.profile;

public final class ConsolidationProfiles {
    private ConsolidationProfiles() {}

    /** Starts a consolidation profile in status open. */
    public static ConsolidationProfile newConsolidationProfile(String code, String label) {
        return new ConsolidationProfile(
                code,
                label,
                0.0,
                "",
                "",
                "",
                "",
                0.0,
                0.0,
                false,
                "",
                ConsolidationProfileStatus.OPEN);
    }
}
