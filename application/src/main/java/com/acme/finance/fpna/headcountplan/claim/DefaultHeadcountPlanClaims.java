package com.acme.finance.fpna.headcountplan.claim;

public final class DefaultHeadcountPlanClaims {
    private DefaultHeadcountPlanClaims() {}

    /** Starts a default headcount plan claim in status idle. */
    public static DefaultHeadcountPlanClaim newDefaultHeadcountPlanClaim(String code, String label) {
        return new DefaultHeadcountPlanClaim(
                code,
                label,
                "",
                false,
                0,
                0.0,
                0.0,
                0,
                0,
                DefaultHeadcountPlanClaimStatus.IDLE);
    }
}
