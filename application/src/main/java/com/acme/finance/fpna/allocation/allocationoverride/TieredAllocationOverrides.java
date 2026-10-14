package com.acme.finance.fpna.allocation.allocationoverride;

public final class TieredAllocationOverrides {
    private TieredAllocationOverrides() {}

    /** Starts a tiered allocation override in status new. */
    public static TieredAllocationOverride newTieredAllocationOverride(String code, String title) {
        return new TieredAllocationOverride(
                code,
                title,
                false,
                "",
                0.0,
                "",
                0,
                0.0,
                false,
                "",
                "",
                TieredAllocationOverrideStatus.NEW);
    }
}
