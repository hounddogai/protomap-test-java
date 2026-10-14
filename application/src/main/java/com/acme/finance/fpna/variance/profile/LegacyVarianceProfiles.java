package com.acme.finance.fpna.variance.profile;

public final class LegacyVarianceProfiles {
    private LegacyVarianceProfiles() {}

    /** Starts a legacy variance profile in status new. */
    public static LegacyVarianceProfile newLegacyVarianceProfile(String code, String title) {
        return new LegacyVarianceProfile(code, title, "", 0.0, "", "", 0, "", "", LegacyVarianceProfileStatus.NEW);
    }
}
