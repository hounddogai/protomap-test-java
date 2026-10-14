package com.acme.finance.leasing.renewal.review;

public final class AdaptiveRenewalProfiles {
    private AdaptiveRenewalProfiles() {}

    /** Starts a adaptive renewal profile in status proposed. */
    public static AdaptiveRenewalProfile newAdaptiveRenewalProfile(String code, String title) {
        return new AdaptiveRenewalProfile(
                code,
                title,
                "",
                0.0,
                0,
                false,
                0.0,
                0.0,
                AdaptiveRenewalProfileStatus.PROPOSED);
    }
}
