package com.acme.finance.fpna.allocation.bundle;

public final class LegacyAllocationDigests {
    private LegacyAllocationDigests() {}

    /** Starts a legacy allocation digest in status idle. */
    public static LegacyAllocationDigest newLegacyAllocationDigest(String code, String name) {
        return new LegacyAllocationDigest(
                code,
                name,
                "",
                0.0,
                "",
                0,
                0,
                0,
                0.0,
                0.0,
                "",
                LegacyAllocationDigestStatus.IDLE);
    }
}
