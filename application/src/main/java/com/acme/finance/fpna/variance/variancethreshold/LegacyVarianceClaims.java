package com.acme.finance.fpna.variance.variancethreshold;

public final class LegacyVarianceClaims {
    private LegacyVarianceClaims() {}

    /** Starts a legacy variance claim in status planned. */
    public static LegacyVarianceClaim newLegacyVarianceClaim(String code, String label) {
        return new LegacyVarianceClaim(
                code,
                label,
                0,
                0.0,
                0.0,
                false,
                0.0,
                0,
                "",
                false,
                LegacyVarianceClaimStatus.PLANNED);
    }
}
