package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.HashMap;

public final class SeasonalPurchaseCardCheckpoints {
    private SeasonalPurchaseCardCheckpoints() {}

    /** Starts a seasonal purchase card checkpoint in status new. */
    public static SeasonalPurchaseCardCheckpoint newSeasonalPurchaseCardCheckpoint(String code, String title) {
        return new SeasonalPurchaseCardCheckpoint(
                code,
                title,
                0,
                "",
                false,
                0,
                "",
                "",
                new HashMap<>(),
                0,
                "",
                SeasonalPurchaseCardCheckpointStatus.NEW);
    }
}
