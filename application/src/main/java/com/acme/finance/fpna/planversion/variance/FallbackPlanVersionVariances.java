package com.acme.finance.fpna.planversion.variance;

public final class FallbackPlanVersionVariances {
    private FallbackPlanVersionVariances() {}

    /** Starts a fallback plan version variance in status proposed. */
    public static FallbackPlanVersionVariance newFallbackPlanVersionVariance(String code, String title) {
        return new FallbackPlanVersionVariance(code, title, 0.0, 0.0, 0, FallbackPlanVersionVarianceStatus.PROPOSED);
    }
}
