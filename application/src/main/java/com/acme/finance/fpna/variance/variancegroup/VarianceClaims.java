package com.acme.finance.fpna.variance.variancegroup;

public final class VarianceClaims {
    private VarianceClaims() {}

    /** Starts a variance claim in status draft. */
    public static VarianceClaim newVarianceClaim(String code, String label) {
        return new VarianceClaim(code, label, "", 0.0, "", false, VarianceClaimStatus.DRAFT);
    }
}
