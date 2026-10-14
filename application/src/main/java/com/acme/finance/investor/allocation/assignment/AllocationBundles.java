package com.acme.finance.investor.allocation.assignment;

public final class AllocationBundles {
    private AllocationBundles() {}

    /** Starts a allocation bundle in status new. */
    public static AllocationBundle newAllocationBundle(String code, String name) {
        return new AllocationBundle(code, name, "", "", false, 0.0, AllocationBundleStatus.NEW);
    }
}
