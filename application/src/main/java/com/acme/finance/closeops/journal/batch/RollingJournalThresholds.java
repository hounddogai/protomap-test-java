package com.acme.finance.closeops.journal.batch;

public final class RollingJournalThresholds {
    private RollingJournalThresholds() {}

    /** Starts a rolling journal threshold in status open. */
    public static RollingJournalThreshold newRollingJournalThreshold(String code, String label) {
        return new RollingJournalThreshold(code, label, 0, "", "", 0.0, RollingJournalThresholdStatus.OPEN);
    }
}
