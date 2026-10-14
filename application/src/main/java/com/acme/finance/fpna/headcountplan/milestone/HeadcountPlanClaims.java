package com.acme.finance.fpna.headcountplan.milestone;

import java.util.ArrayList;

public final class HeadcountPlanClaims {
    private HeadcountPlanClaims() {}

    /** Starts a headcount plan claim in status new. */
    public static HeadcountPlanClaim newHeadcountPlanClaim(String code, String label) {
        return new HeadcountPlanClaim(
                code,
                label,
                "",
                new ArrayList<>(),
                "",
                "",
                "",
                "",
                0,
                HeadcountPlanClaimStatus.NEW);
    }
}
