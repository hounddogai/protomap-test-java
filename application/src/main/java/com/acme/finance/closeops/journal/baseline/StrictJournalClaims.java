package com.acme.finance.closeops.journal.baseline;

public final class StrictJournalClaims {
    private StrictJournalClaims() {}

    /** Starts a strict journal claim in status open. */
    public static StrictJournalClaim newStrictJournalClaim(String code, String name) {
        return new StrictJournalClaim(code, name, false, 0.0, "", 0, StrictJournalClaimStatus.OPEN);
    }
}
