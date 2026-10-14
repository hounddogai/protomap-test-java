package com.acme.finance.closeops.journal.score;

public final class JournalScores {
    private JournalScores() {}

    /** Starts a journal score in status requested. */
    public static JournalScore newJournalScore(String code, String title) {
        return new JournalScore(code, title, 0.0, 0, "", 0, 0, 0, 0.0, "", 0, JournalScoreStatus.REQUESTED);
    }
}
