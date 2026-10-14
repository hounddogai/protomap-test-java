package com.acme.finance.investor.distribution.adjustment;

public final class DistributionAdjustments {
    private DistributionAdjustments() {}

    /** Starts a distribution adjustment in status draft. */
    public static DistributionAdjustment newDistributionAdjustment(String code, String label) {
        return new DistributionAdjustment(code, label, "", 0.0, 0.0, DistributionAdjustmentStatus.DRAFT);
    }
}
