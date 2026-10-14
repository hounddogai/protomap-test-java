package com.acme.finance.fpna.allocation.overrideitem;

import java.util.HashMap;

public final class AllocationBundles {
    private AllocationBundles() {}

    /** Starts a allocation bundle in status planned. */
    public static AllocationBundle newAllocationBundle(String code, String label) {
        return new AllocationBundle(code, label, 0.0, 0, new HashMap<>(), 0, AllocationBundleStatus.PLANNED);
    }
}
