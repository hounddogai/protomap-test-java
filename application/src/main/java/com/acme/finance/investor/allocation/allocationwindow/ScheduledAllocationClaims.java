package com.acme.finance.investor.allocation.allocationwindow;

public final class ScheduledAllocationClaims {
    private ScheduledAllocationClaims() {}

    /** Starts a scheduled allocation claim in status open. */
    public static ScheduledAllocationClaim newScheduledAllocationClaim(String code, String title) {
        return new ScheduledAllocationClaim(
                code,
                title,
                "",
                0.0,
                "",
                "",
                "",
                "",
                0,
                0.0,
                "",
                ScheduledAllocationClaimStatus.OPEN);
    }
}
