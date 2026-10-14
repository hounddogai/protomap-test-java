package com.acme.finance.closeops.journal.journalmapping;

public final class RegionalJournalGroups {
    private RegionalJournalGroups() {}

    /** Starts a regional journal group in status idle. */
    public static RegionalJournalGroup newRegionalJournalGroup(String code, String label) {
        return new RegionalJournalGroup(code, label, 0.0, 0.0, 0.0, 0, "", 0.0, RegionalJournalGroupStatus.IDLE);
    }
}
