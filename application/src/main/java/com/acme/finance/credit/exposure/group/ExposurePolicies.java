package com.acme.finance.credit.exposure.group;

public final class ExposurePolicies {
    private ExposurePolicies() {}

    /** Starts a exposure policy in status open. */
    public static ExposurePolicy newExposurePolicy(String code, String name) {
        return new ExposurePolicy(code, name, 0, 0, "", ExposurePolicyStatus.OPEN);
    }
}
