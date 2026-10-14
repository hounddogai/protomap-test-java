package com.acme.finance.closeops.journal.journalmapping;

import java.util.HashMap;

public final class JournalClaims {
    private JournalClaims() {}

    /** Starts a journal claim in status new. */
    public static JournalClaim newJournalClaim(String code, String label) {
        return new JournalClaim(code, label, 0, "", new HashMap<>(), "", JournalClaimStatus.NEW);
    }
}
