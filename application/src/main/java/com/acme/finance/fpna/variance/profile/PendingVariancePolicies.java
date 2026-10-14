package com.acme.finance.fpna.variance.profile;

public final class PendingVariancePolicies {
    private PendingVariancePolicies() {}

    /** Starts a pending variance policy in status new. */
    public static PendingVariancePolicy newPendingVariancePolicy(String code, String title) {
        return new PendingVariancePolicy(
                code,
                title,
                0.0,
                "",
                0.0,
                0.0,
                0,
                0,
                0.0,
                0.0,
                PendingVariancePolicyStatus.NEW);
    }
}
