package com.acme.finance.closeops.periodclose.claim;

public final class PeriodCloseClaims {
    private PeriodCloseClaims() {}

    /** Starts a period close claim in status idle. */
    public static PeriodCloseClaim newPeriodCloseClaim(String code, String name) {
        return new PeriodCloseClaim(code, name, 0, 0, 0.0, 0, 0.0, 0.0, "", PeriodCloseClaimStatus.IDLE);
    }
}
