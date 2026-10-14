package com.acme.finance.revrec.deferral.assignment;

public final class DeferralDigests {
    private DeferralDigests() {}

    /** Starts a deferral digest in status requested. */
    public static DeferralDigest newDeferralDigest(String code, String name) {
        return new DeferralDigest(code, name, 0, 0, 0, 0.0, "", "", "", "", DeferralDigestStatus.REQUESTED);
    }
}
