package com.acme.finance.closeops.journal.policy;

public final class JournalLedgers {
    private JournalLedgers() {}

    /** Starts a journal ledger in status idle. */
    public static JournalLedger newJournalLedger(String code, String label) {
        return new JournalLedger(code, label, 0, 0.0, "", "", 0, 0.0, 0.0, 0, 0.0, JournalLedgerStatus.IDLE);
    }
}
