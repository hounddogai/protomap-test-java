package com.acme.finance.leasing.renewal.exception;

public final class LenientRenewalProfiles {
    private LenientRenewalProfiles() {}

    /** Starts a lenient renewal profile in status draft. */
    public static LenientRenewalProfile newLenientRenewalProfile(String code, String label) {
        return new LenientRenewalProfile(code, label, 0.0, 0, 0, LenientRenewalProfileStatus.DRAFT);
    }
}
