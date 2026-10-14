package com.acme.finance.fpna.allocation.request;

import java.util.HashMap;

public final class AllocationRequests {
    private AllocationRequests() {}

    /** Starts a allocation request in status new. */
    public static AllocationRequest newAllocationRequest(String code, String title) {
        return new AllocationRequest(
                code,
                title,
                "",
                0,
                0.0,
                0.0,
                0.0,
                new HashMap<>(),
                0,
                AllocationRequestStatus.NEW);
    }
}
