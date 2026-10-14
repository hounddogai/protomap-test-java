package com.acme.finance.fpna.allocation.variance;

public final class ScheduledAllocationDigests {
    private ScheduledAllocationDigests() {}

    /** Starts a scheduled allocation digest in status draft. */
    public static ScheduledAllocationDigest newScheduledAllocationDigest(String code, String name) {
        return new ScheduledAllocationDigest(
                code,
                name,
                "",
                0,
                0,
                0,
                0,
                0,
                0.0,
                0,
                ScheduledAllocationDigestStatus.DRAFT);
    }
}
