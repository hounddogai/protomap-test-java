package com.acme.finance.fpna.allocation.allocationslot;

import java.util.HashMap;

public final class CappedAllocationThresholds {
    private CappedAllocationThresholds() {}

    /** Starts a capped allocation threshold in status draft. */
    public static CappedAllocationThreshold newCappedAllocationThreshold(String code, String name) {
        return new CappedAllocationThreshold(
                code,
                name,
                0,
                new HashMap<>(),
                false,
                CappedAllocationThresholdStatus.DRAFT);
    }
}
