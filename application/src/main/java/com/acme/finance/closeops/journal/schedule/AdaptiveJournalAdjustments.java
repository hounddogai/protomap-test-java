package com.acme.finance.closeops.journal.schedule;

import java.util.ArrayList;

public final class AdaptiveJournalAdjustments {
    private AdaptiveJournalAdjustments() {}

    /** Starts a adaptive journal adjustment in status idle. */
    public static AdaptiveJournalAdjustment newAdaptiveJournalAdjustment(String code, String title) {
        return new AdaptiveJournalAdjustment(
                code,
                title,
                0.0,
                "",
                0,
                "",
                0,
                new ArrayList<>(),
                "",
                "",
                "",
                AdaptiveJournalAdjustmentStatus.IDLE);
    }
}
