package com.acme.finance.investor.distribution.adjustment;

public final class DistributionBundles {
    private DistributionBundles() {}

    /** Starts a distribution bundle in status proposed. */
    public static DistributionBundle newDistributionBundle(String code, String name) {
        return new DistributionBundle(code, name, 0.0, "", false, 0, DistributionBundleStatus.PROPOSED);
    }
}
