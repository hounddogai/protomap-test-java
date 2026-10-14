package com.acme.finance.credit.exposure.policy;

public final class ManualExposurePolicies {
    private ManualExposurePolicies() {}

    /** Starts a manual exposure policy in status planned. */
    public static ManualExposurePolicy newManualExposurePolicy(String code, String name) {
        return new ManualExposurePolicy(code, name, 0, "", "", 0, "", 0.0, "", 0.0, ManualExposurePolicyStatus.PLANNED);
    }
}
