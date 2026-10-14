package com.acme.finance.revrec.deferral.overrideitem;

public final class ManualDeferralClaims {
    private ManualDeferralClaims() {}

    /** Starts a manual deferral claim in status proposed. */
    public static ManualDeferralClaim newManualDeferralClaim(String code, String name) {
        return new ManualDeferralClaim(code, name, "", 0, 0.0, "", 0, 0.0, "", ManualDeferralClaimStatus.PROPOSED);
    }
}
