package com.acme.finance.closeops.journal.journalforecast;

public final class JournalEstimates {
    private JournalEstimates() {}

    /** Starts a journal estimate in status proposed. */
    public static JournalEstimate newJournalEstimate(String code, String name) {
        return new JournalEstimate(code, name, false, "", 0.0, 0.0, false, JournalEstimateStatus.PROPOSED);
    }
}
