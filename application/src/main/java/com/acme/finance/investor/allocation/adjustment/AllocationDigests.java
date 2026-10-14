package com.acme.finance.investor.allocation.adjustment;

import java.util.ArrayList;

public final class AllocationDigests {
    private AllocationDigests() {}

    /** Starts a allocation digest in status new. */
    public static AllocationDigest newAllocationDigest(String code, String label) {
        return new AllocationDigest(code, label, false, "", 0, 0, 0, new ArrayList<>(), AllocationDigestStatus.NEW);
    }
}
