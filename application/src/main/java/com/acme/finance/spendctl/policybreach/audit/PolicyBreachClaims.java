package com.acme.finance.spendctl.policybreach.audit;

public final class PolicyBreachClaims {
    private PolicyBreachClaims() {}

    /** Starts a policy breach claim in status draft. */
    public static PolicyBreachClaim newPolicyBreachClaim(String code, String title) {
        return new PolicyBreachClaim(code, title, 0.0, "", 0, "", 0, false, 0, PolicyBreachClaimStatus.DRAFT);
    }
}
