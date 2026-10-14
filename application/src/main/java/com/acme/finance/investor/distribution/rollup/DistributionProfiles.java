package com.acme.finance.investor.distribution.rollup;

public final class DistributionProfiles {
    private DistributionProfiles() {}

    /** Starts a distribution profile in status planned. */
    public static DistributionProfile newDistributionProfile(String code, String label) {
        return new DistributionProfile(code, label, "", 0.0, "", 0, DistributionProfileStatus.PLANNED);
    }
}
