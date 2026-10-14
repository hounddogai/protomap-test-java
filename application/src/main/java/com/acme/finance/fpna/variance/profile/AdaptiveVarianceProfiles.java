package com.acme.finance.fpna.variance.profile;

public final class AdaptiveVarianceProfiles {
    private AdaptiveVarianceProfiles() {}

    /** Starts a adaptive variance profile in status requested. */
    public static AdaptiveVarianceProfile newAdaptiveVarianceProfile(String code, String name) {
        return new AdaptiveVarianceProfile(code, name, "", "", "", 0.0, "", AdaptiveVarianceProfileStatus.REQUESTED);
    }
}
