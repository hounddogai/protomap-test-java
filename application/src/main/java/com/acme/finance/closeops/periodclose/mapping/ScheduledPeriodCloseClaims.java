package com.acme.finance.closeops.periodclose.mapping;

public final class ScheduledPeriodCloseClaims {
    private ScheduledPeriodCloseClaims() {}

    /** Starts a scheduled period close claim in status idle. */
    public static ScheduledPeriodCloseClaim newScheduledPeriodCloseClaim(String code, String name) {
        return new ScheduledPeriodCloseClaim(code, name, 0.0, "", 0.0, 0, "", ScheduledPeriodCloseClaimStatus.IDLE);
    }
}
