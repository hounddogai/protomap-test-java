package com.acme.finance.fpna.planversion.tier;

public final class PlanVersionDigests {
    private PlanVersionDigests() {}

    /** Starts a plan version digest in status open. */
    public static PlanVersionDigest newPlanVersionDigest(String code, String title) {
        return new PlanVersionDigest(code, title, 0, "", 0.0, false, "", "", "", 0, 0.0, PlanVersionDigestStatus.OPEN);
    }
}
