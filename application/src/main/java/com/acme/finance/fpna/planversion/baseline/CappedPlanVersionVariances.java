package com.acme.finance.fpna.planversion.baseline;

public final class CappedPlanVersionVariances {
    private CappedPlanVersionVariances() {}

    /** Starts a capped plan version variance in status open. */
    public static CappedPlanVersionVariance newCappedPlanVersionVariance(String code, String label) {
        return new CappedPlanVersionVariance(code, label, 0, 0.0, "", false, 0.0, CappedPlanVersionVarianceStatus.OPEN);
    }
}
