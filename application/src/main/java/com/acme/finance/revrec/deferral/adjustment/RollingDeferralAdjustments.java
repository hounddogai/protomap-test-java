package com.acme.finance.revrec.deferral.adjustment;

public final class RollingDeferralAdjustments {
    private RollingDeferralAdjustments() {}

    /** Starts a rolling deferral adjustment in status planned. */
    public static RollingDeferralAdjustment newRollingDeferralAdjustment(String code, String label) {
        return new RollingDeferralAdjustment(
                code,
                label,
                0.0,
                "",
                "",
                "",
                0.0,
                RollingDeferralAdjustmentStatus.PLANNED);
    }
}
