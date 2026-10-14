package com.acme.finance.closeops.journal.journalpolicy;

public final class PendingJournalClaims {
    private PendingJournalClaims() {}

    /** Starts a pending journal claim in status proposed. */
    public static PendingJournalClaim newPendingJournalClaim(String code, String title) {
        return new PendingJournalClaim(code, title, "", 0.0, "", "", 0, 0.0, PendingJournalClaimStatus.PROPOSED);
    }
}
