package com.acme.finance.credit.creditline.profile;

public final class FallbackCreditLineProfiles {
    private FallbackCreditLineProfiles() {}

    /** Starts a fallback credit line profile in status proposed. */
    public static FallbackCreditLineProfile newFallbackCreditLineProfile(String code, String label) {
        return new FallbackCreditLineProfile(
                code,
                label,
                false,
                0,
                "",
                0.0,
                "",
                0,
                0.0,
                FallbackCreditLineProfileStatus.PROPOSED);
    }
}
