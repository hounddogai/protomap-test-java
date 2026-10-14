package com.acme.finance.fpna.planversion.proposal;

public final class PrimaryPlanVersionDigests {
    private PrimaryPlanVersionDigests() {}

    /** Starts a primary plan version digest in status planned. */
    public static PrimaryPlanVersionDigest newPrimaryPlanVersionDigest(String code, String label) {
        return new PrimaryPlanVersionDigest(
                code,
                label,
                false,
                false,
                0,
                "",
                0.0,
                "",
                0.0,
                0,
                PrimaryPlanVersionDigestStatus.PLANNED);
    }
}
