package com.acme.finance.closeops.journal.threshold;

public final class LenientJournalThresholds {
    private LenientJournalThresholds() {}

    /** Starts a lenient journal threshold in status new. */
    public static LenientJournalThreshold newLenientJournalThreshold(String code, String title) {
        return new LenientJournalThreshold(
                code,
                title,
                0.0,
                "",
                "",
                0,
                "",
                0.0,
                "",
                0.0,
                LenientJournalThresholdStatus.NEW);
    }
}
