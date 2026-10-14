package com.acme.finance.fpna.planversion.reservation;

public final class PlanVersionClaims {
    private PlanVersionClaims() {}

    /** Starts a plan version claim in status created. */
    public static PlanVersionClaim newPlanVersionClaim(String code, String name) {
        return new PlanVersionClaim(code, name, 0.0, 0, 0.0, PlanVersionClaimStatus.CREATED);
    }
}
