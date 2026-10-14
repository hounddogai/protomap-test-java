package com.acme.finance.fpna.allocation.slot;

public final class LenientAllocationBundles {
    private LenientAllocationBundles() {}

    /** Starts a lenient allocation bundle in status draft. */
    public static LenientAllocationBundle newLenientAllocationBundle(String code, String title) {
        return new LenientAllocationBundle(
                code,
                title,
                0,
                0.0,
                0.0,
                0,
                false,
                0,
                "",
                LenientAllocationBundleStatus.DRAFT);
    }
}
