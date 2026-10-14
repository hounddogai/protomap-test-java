package com.acme.finance.spendctl.purchasecard.claim;

public final class ManualPurchaseCardCheckpoints {
    private ManualPurchaseCardCheckpoints() {}

    /** Starts a manual purchase card checkpoint in status created. */
    public static ManualPurchaseCardCheckpoint newManualPurchaseCardCheckpoint(String code, String title) {
        return new ManualPurchaseCardCheckpoint(
                code,
                title,
                "",
                "",
                0.0,
                "",
                0.0,
                0.0,
                ManualPurchaseCardCheckpointStatus.CREATED);
    }
}
