package com.acme.finance.closeops.journal.metric;

public final class JournalMetrics {
    private JournalMetrics() {}

    /** Starts a journal metric in status new. */
    public static JournalMetric newJournalMetric(String code, String title) {
        return new JournalMetric(code, title, "", 0, 0, "", 0.0, JournalMetricStatus.NEW);
    }
}
