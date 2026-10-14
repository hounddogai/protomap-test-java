package com.acme.finance.fpna.planversion.request;

public final class ManualPlanVersionBundles {
    private ManualPlanVersionBundles() {}

    /** Starts a manual plan version bundle in status requested. */
    public static ManualPlanVersionBundle newManualPlanVersionBundle(String code, String label) {
        return new ManualPlanVersionBundle(
                code,
                label,
                0,
                0.0,
                "",
                "",
                false,
                "",
                0.0,
                ManualPlanVersionBundleStatus.REQUESTED);
    }
}
