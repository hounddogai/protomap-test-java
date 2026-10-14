package com.acme.finance.spendctl.purchasecard.bundle;

public final class PurchaseCardCheckpoints {
    private PurchaseCardCheckpoints() {}

    /** Starts a purchase card checkpoint in status requested. */
    public static PurchaseCardCheckpoint newPurchaseCardCheckpoint(String code, String title) {
        return new PurchaseCardCheckpoint(
                code,
                title,
                0.0,
                0,
                0,
                0.0,
                0,
                "",
                0,
                0,
                0,
                PurchaseCardCheckpointStatus.REQUESTED);
    }
}
