package com.acme.finance.closeops.journal.forecast;

public final class RollingJournalClaims {
    private RollingJournalClaims() {}

    /** Starts a rolling journal claim in status proposed. */
    public static RollingJournalClaim newRollingJournalClaim(String code, String title) {
        return new RollingJournalClaim(code, title, 0.0, 0, "", RollingJournalClaimStatus.PROPOSED);
    }
}
