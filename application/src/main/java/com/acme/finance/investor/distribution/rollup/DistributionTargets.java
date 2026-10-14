package com.acme.finance.investor.distribution.rollup;

public final class DistributionTargets {
    private DistributionTargets() {}

    /** Starts a distribution target in status draft. */
    public static DistributionTarget newDistributionTarget(String code, String title) {
        return new DistributionTarget(code, title, "", false, 0, 0.0, 0, DistributionTargetStatus.DRAFT);
    }
}
