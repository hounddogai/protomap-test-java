package com.acme.finance.investor.distribution.claim;

public final class DistributionOverrides {
    private DistributionOverrides() {}

    /** Starts a distribution override in status open. */
    public static DistributionOverride newDistributionOverride(String code, String name) {
        return new DistributionOverride(code, name, "", 0.0, "", "", DistributionOverrideStatus.OPEN);
    }
}
