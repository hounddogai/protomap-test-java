package com.acme.finance.closeops.consolidation.metric;

public final class StrictConsolidationProfiles {
    private StrictConsolidationProfiles() {}

    /** Starts a strict consolidation profile in status proposed. */
    public static StrictConsolidationProfile newStrictConsolidationProfile(String code, String label) {
        return new StrictConsolidationProfile(
                code,
                label,
                0,
                "",
                "",
                0.0,
                0.0,
                "",
                0,
                "",
                0.0,
                StrictConsolidationProfileStatus.PROPOSED);
    }
}
