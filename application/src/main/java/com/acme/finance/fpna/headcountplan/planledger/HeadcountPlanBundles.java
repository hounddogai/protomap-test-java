package com.acme.finance.fpna.headcountplan.planledger;

public final class HeadcountPlanBundles {
    private HeadcountPlanBundles() {}

    /** Starts a headcount plan bundle in status planned. */
    public static HeadcountPlanBundle newHeadcountPlanBundle(String code, String name) {
        return new HeadcountPlanBundle(
                code,
                name,
                0,
                "",
                0.0,
                0.0,
                0,
                false,
                0,
                0.0,
                "",
                HeadcountPlanBundleStatus.PLANNED);
    }
}
