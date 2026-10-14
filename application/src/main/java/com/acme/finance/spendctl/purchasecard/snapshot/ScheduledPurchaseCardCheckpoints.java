package com.acme.finance.spendctl.purchasecard.snapshot;

public final class ScheduledPurchaseCardCheckpoints {
    private ScheduledPurchaseCardCheckpoints() {}

    /** Starts a scheduled purchase card checkpoint in status requested. */
    public static ScheduledPurchaseCardCheckpoint newScheduledPurchaseCardCheckpoint(String code, String label) {
        return new ScheduledPurchaseCardCheckpoint(
                code,
                label,
                0.0,
                "",
                0.0,
                "",
                0,
                false,
                0,
                "",
                ScheduledPurchaseCardCheckpointStatus.REQUESTED);
    }
}
