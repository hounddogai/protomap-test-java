package com.acme.finance.closeops.periodclose.variance;

public final class ManualPeriodCloseClaims {
    private ManualPeriodCloseClaims() {}

    /** Starts a manual period close claim in status proposed. */
    public static ManualPeriodCloseClaim newManualPeriodCloseClaim(String code, String label) {
        return new ManualPeriodCloseClaim(
                code,
                label,
                0.0,
                0,
                "",
                0,
                "",
                0,
                "",
                0.0,
                0,
                ManualPeriodCloseClaimStatus.PROPOSED);
    }
}
