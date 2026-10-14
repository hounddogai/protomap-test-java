package com.acme.finance.investor.distribution.assignment;

public final class PrimaryDistributionTargets {
    private PrimaryDistributionTargets() {}

    /** Starts a primary distribution target in status idle. */
    public static PrimaryDistributionTarget newPrimaryDistributionTarget(String code, String label) {
        return new PrimaryDistributionTarget(
                code,
                label,
                0,
                "",
                false,
                "",
                0.0,
                "",
                "",
                PrimaryDistributionTargetStatus.IDLE);
    }
}
