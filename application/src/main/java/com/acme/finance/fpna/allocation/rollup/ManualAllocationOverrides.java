package com.acme.finance.fpna.allocation.rollup;

public final class ManualAllocationOverrides {
    private ManualAllocationOverrides() {}

    /** Starts a manual allocation override in status requested. */
    public static ManualAllocationOverride newManualAllocationOverride(String code, String name) {
        return new ManualAllocationOverride(
                code,
                name,
                0.0,
                0.0,
                0.0,
                0.0,
                0.0,
                "",
                false,
                false,
                0.0,
                ManualAllocationOverrideStatus.REQUESTED);
    }
}
