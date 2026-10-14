package com.acme.finance.fpna.headcountplan.bundle;

public final class LenientHeadcountPlanBundles {
    private LenientHeadcountPlanBundles() {}

    /** Starts a lenient headcount plan bundle in status open. */
    public static LenientHeadcountPlanBundle newLenientHeadcountPlanBundle(String code, String name) {
        return new LenientHeadcountPlanBundle(
                code,
                name,
                0.0,
                0.0,
                "",
                0.0,
                "",
                0,
                0,
                LenientHeadcountPlanBundleStatus.OPEN);
    }
}
