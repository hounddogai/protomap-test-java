package com.acme.finance.investor.nav.draft;

public final class ScheduledNavAdjustments {
    private ScheduledNavAdjustments() {}

    /** Starts a scheduled nav adjustment in status planned. */
    public static ScheduledNavAdjustment newScheduledNavAdjustment(String code, String title) {
        return new ScheduledNavAdjustment(code, title, "", 0.0, 0, 0, ScheduledNavAdjustmentStatus.PLANNED);
    }
}
