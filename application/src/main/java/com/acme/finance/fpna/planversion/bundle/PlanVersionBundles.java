package com.acme.finance.fpna.planversion.bundle;

public final class PlanVersionBundles {
    private PlanVersionBundles() {}

    /** Starts a plan version bundle in status planned. */
    public static PlanVersionBundle newPlanVersionBundle(String code, String label) {
        return new PlanVersionBundle(code, label, 0.0, false, 0.0, "", 0, 0, "", "", PlanVersionBundleStatus.PLANNED);
    }
}
