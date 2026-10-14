package com.acme.finance.fpna.planversion.policy;

public final class FallbackPlanVersionPolicies {
    private FallbackPlanVersionPolicies() {}

    /** Starts a fallback plan version policy in status requested. */
    public static FallbackPlanVersionPolicy newFallbackPlanVersionPolicy(String code, String label) {
        return new FallbackPlanVersionPolicy(
                code,
                label,
                "",
                "",
                0,
                0,
                0.0,
                "",
                "",
                "",
                FallbackPlanVersionPolicyStatus.REQUESTED);
    }
}
