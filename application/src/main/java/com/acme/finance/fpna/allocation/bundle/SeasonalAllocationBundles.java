package com.acme.finance.fpna.allocation.bundle;

public final class SeasonalAllocationBundles {
    private SeasonalAllocationBundles() {}

    /** Starts a seasonal allocation bundle in status proposed. */
    public static SeasonalAllocationBundle newSeasonalAllocationBundle(String code, String label) {
        return new SeasonalAllocationBundle(
                code,
                label,
                0.0,
                "",
                0,
                false,
                0,
                "",
                0,
                0.0,
                SeasonalAllocationBundleStatus.PROPOSED);
    }
}
