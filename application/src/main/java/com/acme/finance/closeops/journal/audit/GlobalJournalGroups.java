package com.acme.finance.closeops.journal.audit;

import java.util.ArrayList;

public final class GlobalJournalGroups {
    private GlobalJournalGroups() {}

    /** Starts a global journal group in status requested. */
    public static GlobalJournalGroup newGlobalJournalGroup(String code, String name) {
        return new GlobalJournalGroup(
                code,
                name,
                new ArrayList<>(),
                0,
                0,
                0.0,
                false,
                0.0,
                GlobalJournalGroupStatus.REQUESTED);
    }
}
