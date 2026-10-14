package com.acme.finance.closeops.periodclose.agreement;

public final class PendingPeriodCloseClaims {
    private PendingPeriodCloseClaims() {}

    /** Starts a pending period close claim in status idle. */
    public static PendingPeriodCloseClaim newPendingPeriodCloseClaim(String code, String title) {
        return new PendingPeriodCloseClaim(code, title, 0.0, "", "", "", 0.0, PendingPeriodCloseClaimStatus.IDLE);
    }
}
