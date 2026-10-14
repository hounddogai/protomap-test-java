package com.acme.finance.closeops.journal.policy;

public final class RegionalJournalLedgers {
    private RegionalJournalLedgers() {}

    /** Starts a regional journal ledger in status proposed. */
    public static RegionalJournalLedger newRegionalJournalLedger(String code, String title) {
        return new RegionalJournalLedger(
                code,
                title,
                "",
                "",
                "",
                0,
                0.0,
                0,
                "",
                "",
                0.0,
                RegionalJournalLedgerStatus.PROPOSED);
    }
}
