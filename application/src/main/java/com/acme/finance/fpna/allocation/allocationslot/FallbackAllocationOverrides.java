package com.acme.finance.fpna.allocation.allocationslot;

import java.util.ArrayList;

public final class FallbackAllocationOverrides {
    private FallbackAllocationOverrides() {}

    /** Starts a fallback allocation override in status draft. */
    public static FallbackAllocationOverride newFallbackAllocationOverride(String code, String label) {
        return new FallbackAllocationOverride(
                code,
                label,
                new ArrayList<>(),
                "",
                "",
                0,
                FallbackAllocationOverrideStatus.DRAFT);
    }
}
