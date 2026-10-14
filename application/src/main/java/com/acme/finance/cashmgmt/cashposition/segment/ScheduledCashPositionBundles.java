package com.acme.finance.cashmgmt.cashposition.segment;

public final class ScheduledCashPositionBundles {
    private ScheduledCashPositionBundles() {}

    /** Starts a scheduled cash position bundle in status planned. */
    public static ScheduledCashPositionBundle newScheduledCashPositionBundle(String code, String title) {
        return new ScheduledCashPositionBundle(
                code,
                title,
                "",
                "",
                "",
                "",
                0,
                ScheduledCashPositionBundleStatus.PLANNED);
    }
}
