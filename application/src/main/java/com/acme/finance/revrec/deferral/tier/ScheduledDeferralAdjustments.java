package com.acme.finance.revrec.deferral.tier;

public final class ScheduledDeferralAdjustments {
    private ScheduledDeferralAdjustments() {}

    /** Starts a scheduled deferral adjustment in status planned. */
    public static ScheduledDeferralAdjustment newScheduledDeferralAdjustment(String code, String label) {
        return new ScheduledDeferralAdjustment(code, label, 0, "", 0, ScheduledDeferralAdjustmentStatus.PLANNED);
    }
}
