package com.acme.finance.closeops.consolidation.consolidationprofile;

public final class PrimaryConsolidationProfiles {
    private PrimaryConsolidationProfiles() {}

    /** Starts a primary consolidation profile in status open. */
    public static PrimaryConsolidationProfile newPrimaryConsolidationProfile(String code, String title) {
        return new PrimaryConsolidationProfile(code, title, 0.0, 0.0, "", 0.0, PrimaryConsolidationProfileStatus.OPEN);
    }
}
