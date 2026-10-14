package com.acme.finance.spendctl.policybreach.adjustment;

public final class CappedPolicyBreachClaims {
    private CappedPolicyBreachClaims() {}

    /** Starts a capped policy breach claim in status new. */
    public static CappedPolicyBreachClaim newCappedPolicyBreachClaim(String code, String title) {
        return new CappedPolicyBreachClaim(code, title, 0, "", 0.0, "", CappedPolicyBreachClaimStatus.NEW);
    }
}
