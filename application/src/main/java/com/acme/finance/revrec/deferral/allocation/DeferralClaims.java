package com.acme.finance.revrec.deferral.allocation;

public final class DeferralClaims {
    private DeferralClaims() {}

    /** Starts a deferral claim in status planned. */
    public static DeferralClaim newDeferralClaim(String code, String label) {
        return new DeferralClaim(code, label, 0, "", 0, 0.0, 0.0, DeferralClaimStatus.PLANNED);
    }
}
