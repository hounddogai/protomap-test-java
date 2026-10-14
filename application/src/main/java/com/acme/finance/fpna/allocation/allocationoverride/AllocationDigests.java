package com.acme.finance.fpna.allocation.allocationoverride;

public final class AllocationDigests {
    private AllocationDigests() {}

    /** Starts a allocation digest in status planned. */
    public static AllocationDigest newAllocationDigest(String code, String title) {
        return new AllocationDigest(code, title, 0, "", false, "", 0, 0.0, "", "", "", AllocationDigestStatus.PLANNED);
    }
}
